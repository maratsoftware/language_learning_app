package com.diploma.server.repositories.dictionary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.diploma.server.models.dictionary.Word;

@Repository
public interface WordRepository extends JpaRepository<Word, Long> {
    
}
