package com.diploma.server.dtos.standart.dictionary;

import org.springframework.data.annotation.Transient;

import com.diploma.server.validations.dictionary.word_translations.ValidLanguageId;
import com.diploma.server.validations.dictionary.word_translations.ValidWordId;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WordTranslateDTO {
    @Transient
    private Long id;

    @ValidWordId
    @NotNull(message = "Слово для перевода не выбрано")
    private Long word_id;

    @ValidLanguageId
    @NotNull(message = "Язык перевода не выбран")
    private long language_id;

    @NotBlank(message = "Текст перевода не написан")
    @Size(min = 1, max = 100, message = "Размер перевода слова от 1 до 100 символов")
    private String text;

    @NotBlank(message = "Аудио для перевода не указано")
    @Size(max = 255, message = "Длинна названия аудиофайла слишком большая")
    private String audio;
}
