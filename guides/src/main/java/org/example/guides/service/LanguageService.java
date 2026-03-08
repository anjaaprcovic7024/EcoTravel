package org.example.guides.service;

import lombok.AllArgsConstructor;
import org.example.guides.repository.LanguageRepository;
import org.springframework.stereotype.Service;

@Service @AllArgsConstructor
public class LanguageService {
    private LanguageRepository languageRepository;
}
