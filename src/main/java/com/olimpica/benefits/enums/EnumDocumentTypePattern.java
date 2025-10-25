package com.olimpica.benefits.enums;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Constraint(validatedBy = EnumDocumentTypePatternValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface EnumDocumentTypePattern {
    String regexp();
    String message() default "Tipo de documento no valido";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
