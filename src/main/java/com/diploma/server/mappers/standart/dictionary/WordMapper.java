package com.diploma.server.mappers.standart.dictionary;

import com.diploma.server.dtos.standart.dictionary.WordDTO;
import com.diploma.server.models.dictionary.Word;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface WordMapper {
    WordMapper INSTANCE = Mappers.getMapper(WordMapper.class);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "text", target = "text")
    WordDTO toDto(Word word);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "text", source = "text")
    @Mapping(target = "wordTranslates", ignore = true)
    Word toEntity(WordDTO wordDTO);
}