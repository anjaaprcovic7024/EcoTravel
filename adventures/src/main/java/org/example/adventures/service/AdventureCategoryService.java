package org.example.adventures.service;

import lombok.AllArgsConstructor;
import org.example.adventures.repository.AdventureCategoryRepository;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AdventureCategoryService {

    private AdventureCategoryRepository categoryRepository;
}
