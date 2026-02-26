package com.diploma.server.mappers.standart.dictionary;

import com.diploma.server.dtos.standart.dictionary.WordTranslateDTO;
import com.diploma.server.models.dictionary.WordTranslate;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface WordTranslateMapper {
    WordTranslateMapper INSTANCE = Mappers.getMapper(WordTranslateMapper.class);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "word.id", target = "word_id")
    @Mapping(source = "language.id", target = "language_id")
    @Mapping(source = "text", target = "text")
    @Mapping(source = "audio", target = "audio")
    WordTranslateDTO toDto(WordTranslate wordTranslate);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "word.id", source = "word_id")
    @Mapping(target = "language.id", source = "language_id")
    @Mapping(target = "text", source = "text")
    @Mapping(target = "audio", source = "audio")
    @Mapping(target = "favoriteWords", ignore = true)
    WordTranslate toEntity(WordTranslateDTO wordTranslateDTO);
}