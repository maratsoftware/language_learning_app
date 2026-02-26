package com.diploma.server.mappers.extended.user;

import com.diploma.server.dtos.extended.user.ExtendedUserDTO;
import com.diploma.server.mappers.standart.dictionary.FavoriteWordMapper;
import com.diploma.server.mappers.standart.user.UserMapper;
import com.diploma.server.models.user.User;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(uses = {UserMapper.class, FavoriteWordMapper.class}, componentModel = "spring")
public interface ExtendedUserMapper {
    ExtendedUserMapper INSTANCE = Mappers.getMapper(ExtendedUserMapper.class);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "name", target = "name")
    @Mapping(source = "email", target = "email")
    @Mapping(source = "password", target = "password")
    @Mapping(source = "language.id", target = "language_id")
    @Mapping(source = "favoriteWords", target = "favoriteWords")
    ExtendedUserDTO toDto(User user);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "password", source = "password")
    @Mapping(target = "language.id", source = "language_id")
    @Mapping(target = "favoriteWords", source = "favoriteWords")
    User toEntity(ExtendedUserDTO extendedUserDTO);
}