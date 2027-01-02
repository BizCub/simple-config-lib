package io.github.bizcub.simpleConfigLib.autoconfig.gui;

import com.mojang.logging.LogUtils;

import java.io.IOException;
import java.lang.classfile.ClassFile;
import java.lang.classfile.Opcode;
import java.lang.classfile.instruction.FieldInstruction;
import java.lang.classfile.instruction.LineNumber;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

final class ConfigOrder {
    static void sort(Class<?> type, List<Member> members) {
        if (members.stream().noneMatch(Method.class::isInstance)) return;

        Map<String, Integer> fields = new HashMap<>();
        Map<String, Integer> buttons = new HashMap<>();
        try (var input = type.getResourceAsStream("/" + type.getName().replace('.', '/') + ".class")) {
            if (input == null) return;
            var model = ClassFile.of().parse(input.readAllBytes());
            for (var method : model.methods()) {
                if (!method.methodType().equalsString("()V") || method.code().isEmpty()) continue;
                String name = method.methodName().stringValue();
                int line = 0;
                for (var element : method.code().get()) {
                    if (element instanceof LineNumber number) {
                        line = number.line();
                        if (!name.equals("<init>")) {
                            buttons.put(name, line);
                            break;
                        }
                    } else if (line > 0 && element instanceof FieldInstruction field
                            && field.opcode() == Opcode.PUTFIELD && field.owner().equals(model.thisClass())) {
                        fields.putIfAbsent(field.name().stringValue(), line);
                    }
                }
            }
        } catch (IOException | RuntimeException e) {
            LogUtils.getLogger().debug("Cannot read declaration order for {}", type, e);
            return;
        }

        Map<Member, Integer> positions = new HashMap<>();
        int previous = 0;
        for (Member member : members) {
            if (member instanceof Field) {
                previous = Math.max(previous, fields.getOrDefault(member.getName(), previous));
                positions.put(member, previous);
            } else {
                positions.put(member, buttons.getOrDefault(member.getName(), Integer.MAX_VALUE));
            }
        }
        members.sort(Comparator.comparingInt(positions::get));
    }
}
