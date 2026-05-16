package org.jetbrains.annotations;

import java.lang.annotation.*;

@Documented
@Retention(RetentionPolicy.CLASS)
@Target({ElementType.TYPE_USE, ElementType.METHOD})
public @interface Nls {
    Capitalization capitalization() default Capitalization.NotSpecified;

    enum Capitalization {
        NotSpecified,
        Title,
        Sentence
    }
}
