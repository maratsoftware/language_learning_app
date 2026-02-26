package com.diploma.server.mappers.standart.dictionary;

import com.diploma.server.dtos.standart.dictionary.FavoriteWordDTO;
import com.diploma.server.models.dictionary.FavoriteWord;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface FavoriteWordMapper {
    FavoriteWordMapper INSTANCE = Mappers.getMapper(FavoriteWordMapper.class);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "user.id", target = "user_id")
    @Mapping(source = "wordTranslate.id", target = "word_translate_id")
    FavoriteWordDTO toDto(FavoriteWord favoriteWord);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "user.id", source = "user_id")
    @Mapping(target = "wordTranslate.id", source = "word_translate_id")
    FavoriteWord toEntity(FavoriteWordDTO favoriteWordDTO);
}