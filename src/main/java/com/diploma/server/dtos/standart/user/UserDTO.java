package com.diploma.server.dtos.standart.user;

import org.springframework.data.annotation.Transient;

import com.diploma.server.validations.user.ValidLanguageId;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDTO {
    @Transient
    private Long id;

    @NotBlank(message = "Имя пользователя не написано")
    @Size(min = 2, max = 20, message = "Размер имени пользователя от 2 до 20 символов")
    private String name;

    @NotBlank(message = "Электронная почта пользователя не написана")
    @Size(max = 50, message = "Адрес электронной почты слишком длинный")
    private String email;

    @NotBlank(message = "Пароль пользователя не написан")
    @Size(min = 8, max = 20, message = "Длинна пароля должна быть от 8 до 20 символов")
    private String password;

    @ValidLanguageId
    private Long language_id;
}
