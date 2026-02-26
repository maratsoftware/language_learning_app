package com.diploma.server.impls.user;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.diploma.server.dtos.response.LanguageWordsResponse;
import com.diploma.server.dtos.standart.dictionary.WordDTO;
import com.diploma.server.dtos.standart.dictionary.WordTranslateDTO;
import com.diploma.server.dtos.standart.user.LanguageDTO;
import com.diploma.server.mappers.standart.dictionary.WordMapper;
import com.diploma.server.mappers.standart.dictionary.WordTranslateMapper;
import com.diploma.server.mappers.standart.user.LanguageMapper;
import com.diploma.server.repositories.dictionary.WordRepository;
import com.diploma.server.repositories.dictionary.WordTranslateRepository;
import com.diploma.server.repositories.user.LanguageRepository;
import com.diploma.server.services.user.LanguageService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class LanguageServiceImpl implements LanguageService {
    
    private final LanguageRepository languageRepository;
    private final WordRepository wordRepository;
    private final WordTranslateRepository wordTranslateRepository;
    private final WordMapper wordMapper;
    private final LanguageMapper languageMapper;
    private final WordTranslateMapper wordTranslateMapper;

    @Override
    public List<LanguageDTO> getAllLanguages(){
        return languageRepository.findAll().stream()
        .map(languageMapper::toDto)
        .collect(Collectors.toList());
    }

    @Override
    public List<LanguageWordsResponse> getLanguageWords(Long languageId) {

        List<LanguageWordsResponse> languageWords = new ArrayList<>();

        List<WordDTO> russianWords = wordRepository.findAll().stream().
        map(wordMapper::toDto)
        .collect(Collectors.toList());

        for(WordDTO word : russianWords) {
            WordTranslateDTO translation = wordTranslateMapper.toDto(wordTranslateRepository.findByWordIdAndLanguageId(word.getId(), languageId));
            if (translation != null) {
                languageWords.add(new LanguageWordsResponse(
                        word.getText(),
                        translation.getText(),
                        translation.getAudio()
                ));
            } else {
                languageWords.add(new LanguageWordsResponse(
                        word.getText(),
                        null,
                        null
                ));
            }
        }
        return languageWords;
    }

    @Override
    public void createLanguage(LanguageDTO languageDTO){
        languageRepository.save(languageMapper.toEntity(languageDTO));
    }

    @Override
    public void deleteLanguageById(Long languageId) {
        languageRepository.deleteById(languageId);
    }

    @Override
    public void updateLanguage(LanguageDTO languageDTO) {
        languageRepository.save(languageMapper.toEntity(languageDTO));
    }
}
