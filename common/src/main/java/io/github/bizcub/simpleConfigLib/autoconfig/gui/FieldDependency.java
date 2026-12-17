package io.github.bizcub.simpleConfigLib.autoconfig.gui;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.logging.LogUtils;
import io.github.bizcub.simpleConfigLib.autoconfig.annotation.DependsOn;
import net.minecraft.advancements.predicates.MinMaxBounds;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

record FieldDependency(Object owner, Field source, List<Predicate<Object>> tests, boolean invert, boolean hide) {
    static FieldDependency create(Object owner, Field target) {
        DependsOn condition = target.getAnnotation(DependsOn.class);
        if (condition == null) return null;
        try {
            Field source = owner.getClass().getDeclaredField(condition.field());
            if (source.equals(target) || Modifier.isStatic(source.getModifiers()) || !source.trySetAccessible()) {
                throw new IllegalArgumentException("Expected another instance field");
            }
            List<Predicate<Object>> tests = new ArrayList<>();
            for (String value : condition.value()) tests.add(compile(source.getType(), value));
            if (tests.isEmpty()) throw new IllegalArgumentException("Missing condition value");
            return new FieldDependency(owner, source, tests, condition.invert(), condition.hide());
        } catch (ReflectiveOperationException | IllegalArgumentException | CommandSyntaxException e) {
            LogUtils.getLogger().warn("Ignoring invalid @DependsOn for {} referencing {}", target, condition.field(), e);
            return null;
        }
    }

    boolean matches() {
        try {
            Object value = source.get(owner);
            return invert != (value != null && tests.stream().anyMatch(test -> test.test(value)));
        } catch (IllegalAccessException e) {
            throw new IllegalStateException(e);
        }
    }

    private static Predicate<Object> compile(Class<?> type, String value) throws CommandSyntaxException {
        if (type == String.class) return value::equals;
        if (type == boolean.class || type == Boolean.class) {
            if (!value.equalsIgnoreCase("true") && !value.equalsIgnoreCase("false")) {
                throw new IllegalArgumentException("Expected true or false");
            }
            return Boolean.valueOf(value)::equals;
        }
        if (type.isEnum()) {
            return Arrays.stream(type.getEnumConstants()).filter(v -> ((Enum<?>) v).name().equals(value))
                    .findFirst().orElseThrow(() -> new IllegalArgumentException("Unknown enum constant " + value))::equals;
        }
        if (type == int.class || type == Integer.class) return range(value, Integer.class, Integer::valueOf);
        if (type == long.class || type == Long.class) return range(value, Long.class, Long::valueOf);
        if (type == float.class || type == Float.class) return range(value, Float.class, Float::valueOf);
        if (type == double.class || type == Double.class) return range(value, Double.class, Double::valueOf);
        throw new IllegalArgumentException("Unsupported dependency type " + type);
    }

    private static <T extends Number & Comparable<T>> Predicate<Object> range(
            String value, Class<T> type, Function<String, T> parse) throws CommandSyntaxException {
        StringReader reader = new StringReader(value);
        var bounds = MinMaxBounds.Bounds.fromNumberReader(reader, parse, CommandSyntaxException.BUILT_IN_EXCEPTIONS::readerInvalidDouble);
        if (reader.canRead() || bounds.isAny() || bounds.areSwapped()) {
            throw new IllegalArgumentException("Invalid range " + value);
        }
        var range = bounds.asRange();
        return number -> range.contains(type.cast(number));
    }
}
