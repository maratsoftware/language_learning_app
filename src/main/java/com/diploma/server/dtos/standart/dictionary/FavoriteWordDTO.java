package com.diploma.server.dtos.standart.dictionary;

import org.springframework.data.annotation.Transient;

import com.diploma.server.validations.dictionary.favorite_words.ValidUserId;
import com.diploma.server.validations.dictionary.favorite_words.ValidWordTranslateId;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FavoriteWordDTO { 
    @Transient
    private Long id;

    @ValidUserId
    @NotNull(message = "Пользователь для избранного слова не указан")
    private String user_id;

    @ValidWordTranslateId
    @NotNull(message = "Слово для добавления в избранное не указан")
    private Long word_translate_id;
}
