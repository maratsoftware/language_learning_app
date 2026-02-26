package com.diploma.server.mappers.standart.user;

import com.diploma.server.dtos.standart.user.UserDTO;
import com.diploma.server.models.user.User;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "name", target = "name")
    @Mapping(source = "email", target = "email")
    @Mapping(source = "password", target = "password")
    @Mapping(source = "language.id", target = "language_id")
    UserDTO toDto(User user);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "password", source = "password")
    @Mapping(target = "language.id", source = "language_id")
    @Mapping(target = "favoriteWords", ignore = true)
    User toEntity(UserDTO userDTO);
}