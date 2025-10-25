package com.olimpica.benefits.enums;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class EnumDocumentTypePatternValidator implements ConstraintValidator<EnumDocumentTypePattern, String> {

    private Pattern pattern;

    @Override
    public void initialize(EnumDocumentTypePattern constraintAnnotation) {
        this.pattern = Pattern.compile(constraintAnnotation.regexp());
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext constraintValidatorContext) {
        if (value == null) {
            return true;
        }
        Matcher matcher = pattern.matcher(value);

        return matcher.matches();
    }

}
