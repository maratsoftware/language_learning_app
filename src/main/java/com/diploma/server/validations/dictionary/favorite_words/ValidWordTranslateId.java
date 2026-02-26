package com.diploma.server.validations.dictionary.favorite_words;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = WordTranslateIdValidator.class)
@Target({ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidWordTranslateId {
    String message() default "Перевод слова с указанным ID не существует";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}