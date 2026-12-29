package io.github.bizcub.simpleConfigLib.autoconfig.selector;

import net.minecraft.network.chat.Component;

public record SelectorEntry(String value, Component name, SelectorIcon icon) {
    static SelectorEntry missing(String value, SelectorIcon icon) {
        return new SelectorEntry(value, Component.translatable("text.simple_config_lib.selector.empty"), icon);
    }

    public SelectorEntry(String value, Component name) {
        this(value, name, null);
    }
}
