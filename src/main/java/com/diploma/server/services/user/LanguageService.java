package com.diploma.server.services.user;

import java.util.List;

import com.diploma.server.dtos.response.LanguageWordsResponse;
import com.diploma.server.dtos.standart.user.LanguageDTO;

public interface LanguageService {
    
    List<LanguageDTO> getAllLanguages();
    
    List<LanguageWordsResponse> getLanguageWords(Long id);

    void createLanguage(LanguageDTO languageDTO);

    void deleteLanguageById(Long id);

    void updateLanguage(LanguageDTO languageDTO);
}
