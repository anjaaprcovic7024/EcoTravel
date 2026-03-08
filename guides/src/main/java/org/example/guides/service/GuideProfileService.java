package org.example.guides.service;

import lombok.AllArgsConstructor;
import org.example.guides.repository.GuideProfileRepository;
import org.springframework.stereotype.Service;

@Service @AllArgsConstructor
public class GuideProfileService {
    private GuideProfileRepository guideProfileRepository;
}
