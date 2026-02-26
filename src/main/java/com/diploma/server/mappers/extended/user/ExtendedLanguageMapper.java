package com.diploma.server.mappers.extended.user;

import com.diploma.server.dtos.extended.user.ExtendedLanguageDTO;
import com.diploma.server.mappers.standart.dictionary.WordTranslateMapper;
import com.diploma.server.mappers.standart.user.LanguageMapper;
import com.diploma.server.models.user.Language;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(uses = {LanguageMapper.class, WordTranslateMapper.class}, componentModel = "spring")
public interface ExtendedLanguageMapper {
    ExtendedLanguageMapper INSTANCE = Mappers.getMapper(ExtendedLanguageMapper.class);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "name", target = "name")
    @Mapping(source = "flag", target = "flag")
    @Mapping(source = "wordTranslates", target = "wordTranslates")
    ExtendedLanguageDTO toDto(Language language);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    @Mapping(target = "flag", source = "flag")
    @Mapping(target = "wordTranslates", source = "wordTranslates")
    @Mapping(target = "users", ignore = true)
    Language toEntity(ExtendedLanguageDTO extendedLanguageDTO);
}