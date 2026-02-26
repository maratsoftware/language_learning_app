package com.diploma.server.validations.dictionary.word_translations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.AllArgsConstructor;

import org.springframework.stereotype.Component;

import com.diploma.server.repositories.user.LanguageRepository;

@Component
@AllArgsConstructor
public class LanguageIdValidator implements ConstraintValidator<ValidLanguageId, Long> {

    private final LanguageRepository languageRepository;

    @Override
    public boolean isValid(Long languageId, ConstraintValidatorContext context) {
        if (languageId == null) {
            return false;
        }
        return languageRepository.existsById(languageId);
    }
}