package com.diploma.server.controllers.user;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.diploma.server.dtos.response.LanguageWordsResponse;
import com.diploma.server.dtos.standart.user.LanguageDTO;
import com.diploma.server.services.user.LanguageService;

import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
@RequestMapping("/languages")
public class LanguageController {
    
    private final LanguageService languageService;

    @GetMapping
    public String getAllLanguages(Model model){
        List<LanguageDTO> languages = languageService.getAllLanguages();
        model.addAttribute("languages", languages);
        return "languages/all";
    }

    @GetMapping("/{id}")
    public String getLanguageWords(Model model, @PathVariable Long id){
        List<LanguageWordsResponse> words = languageService.getLanguageWords(id);
        model.addAttribute("words", words);
        return "languages/words";
    }
}
