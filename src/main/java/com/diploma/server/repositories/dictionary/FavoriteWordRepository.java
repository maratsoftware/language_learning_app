package com.diploma.server.repositories.dictionary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.diploma.server.models.dictionary.FavoriteWord;

@Repository
public interface FavoriteWordRepository extends JpaRepository<FavoriteWord, Long> {
    
}
