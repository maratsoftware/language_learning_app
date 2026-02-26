package com.diploma.server.repositories.dictionary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.diploma.server.models.dictionary.WordTranslate;

@Repository
public interface WordTranslateRepository extends JpaRepository<WordTranslate, Long> {

    WordTranslate findByWordIdAndLanguageId(Long wordId, Long languageId);
}
