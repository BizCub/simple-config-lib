package io.github.bizcub.simpleConfigLib.autoconfig.selector;

import net.minecraft.network.chat.Component;

import java.util.List;

@FunctionalInterface
public interface StringSelectorProvider {
    List<SelectorEntry> entries();

    default SelectorEntry resolve(String value) {
        return entries().stream().filter(entry -> entry.value().equals(value)).findFirst()
                .orElseGet(() -> allowCustomValues()
                        ? new SelectorEntry(value, Component.literal(value))
                        : SelectorEntry.missing(value, null));
    }

    default boolean allowCustomValues() {
        return true;
    }
}
