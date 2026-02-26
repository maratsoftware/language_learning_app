package com.diploma.server.validations.dictionary.favorite_words;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.AllArgsConstructor;

import org.springframework.stereotype.Component;

import com.diploma.server.repositories.dictionary.WordTranslateRepository;

@Component
@AllArgsConstructor
public class WordTranslateIdValidator implements ConstraintValidator<ValidWordTranslateId, Long> {

    private final WordTranslateRepository wordTranslateRepository;

    @Override
    public boolean isValid(Long wordTranslateId, ConstraintValidatorContext context) {
        if (wordTranslateId == null) {
            return false;
        }
        return wordTranslateRepository.existsById(wordTranslateId);
    }
}