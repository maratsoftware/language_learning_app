package com.diploma.server.dtos.standart.dictionary;

import org.springframework.data.annotation.Transient;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WordDTO {  
    @Transient
    private Long id;

    @NotBlank(message = "Текст слова не указан")
    @Size(min = 1, max = 100, message = "Размер слова должен быть от 1 до 100 символов")
    private String text;
}
