package com.diploma.server.repositories.user;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.diploma.server.dtos.standart.user.LanguageDTO;
import com.diploma.server.models.user.Language;

@Repository
public interface LanguageRepository extends JpaRepository<Language, Long> {
    
    List<LanguageDTO> findExtendedLanguageById(Long id);
}
