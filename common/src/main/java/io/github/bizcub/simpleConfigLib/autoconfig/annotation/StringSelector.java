package io.github.bizcub.simpleConfigLib.autoconfig.annotation;

import io.github.bizcub.simpleConfigLib.autoconfig.selector.StringSelectorProvider;

import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface StringSelector {
    Class<? extends StringSelectorProvider> value();
}
