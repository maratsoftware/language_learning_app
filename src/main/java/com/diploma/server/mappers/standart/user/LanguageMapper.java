package com.diploma.server.mappers.standart.user;

import com.diploma.server.dtos.standart.user.LanguageDTO;
import com.diploma.server.models.user.Language;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface LanguageMapper {
    LanguageMapper INSTANCE = Mappers.getMapper(LanguageMapper.class);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "name", target = "name")
    @Mapping(source = "flag", target = "flag")
    LanguageDTO toDto(Language language);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    @Mapping(target = "flag", source = "flag")
    @Mapping(target = "users", ignore = true)
    @Mapping(target = "wordTranslates", ignore = true)
    Language toEntity(LanguageDTO languageDTO);
}