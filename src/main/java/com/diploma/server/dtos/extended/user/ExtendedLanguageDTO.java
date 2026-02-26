package com.diploma.server.dtos.extended.user;

import java.util.List;

import com.diploma.server.dtos.standart.dictionary.WordTranslateDTO;
import com.diploma.server.dtos.standart.user.LanguageDTO;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
public class ExtendedLanguageDTO extends LanguageDTO {
    
    private List<WordTranslateDTO> wordTranslates;
}
