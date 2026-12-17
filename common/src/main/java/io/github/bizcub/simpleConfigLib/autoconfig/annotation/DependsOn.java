package io.github.bizcub.simpleConfigLib.autoconfig.annotation;

import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface DependsOn {
    String field();
    String[] value() default {"true"};
    boolean invert() default false;
    boolean hide() default false;
}
