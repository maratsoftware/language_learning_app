package com.diploma.server.validations.dictionary.word_translations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.AllArgsConstructor;

import org.springframework.stereotype.Component;

import com.diploma.server.repositories.dictionary.WordRepository;

@Component
@AllArgsConstructor
public class WordIdValidator implements ConstraintValidator<ValidWordId, Long> {

    private final WordRepository wordRepository;

    @Override
    public boolean isValid(Long wordId, ConstraintValidatorContext context) {
        if (wordId == null) {
            return false;
        }
        return wordRepository.existsById(wordId);
    }
}