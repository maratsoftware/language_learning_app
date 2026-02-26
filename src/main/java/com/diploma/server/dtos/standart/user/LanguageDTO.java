package com.diploma.server.dtos.standart.user;

import org.springframework.data.annotation.Transient;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LanguageDTO {
    @Transient
    private Long id;

    @NotBlank(message = "Название языка не написано")
    @Size(max = 50, message = "Название языка не должно превышать 50 символов")
    private String name;

    @NotBlank(message = "Флаг не указан")
    @Size(max = 255, message = "Размер файла с флагом слишком большой")
    private String flag;
}
