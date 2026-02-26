package com.diploma.server.validations.dictionary.favorite_words;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.AllArgsConstructor;

import org.springframework.stereotype.Component;

import com.diploma.server.repositories.user.UserRepository;

@Component
@AllArgsConstructor
public class UserIdValidator implements ConstraintValidator<ValidUserId, Long> {

    private final UserRepository userRepository;

    @Override
    public boolean isValid(Long userId, ConstraintValidatorContext context) {
        if (userId == null) {
            return false;
        }
        return userRepository.existsById(userId);
    }
}