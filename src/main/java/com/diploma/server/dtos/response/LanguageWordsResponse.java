package com.diploma.server.dtos.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class LanguageWordsResponse {

    private String russianText;

    private String translateText;

    private String translateAudio;
}