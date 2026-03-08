package org.example.guides.service;

import lombok.AllArgsConstructor;
import org.example.guides.repository.CertificationRepository;
import org.springframework.stereotype.Service;

@Service @AllArgsConstructor
public class CertificationService {
    private CertificationRepository certificationRepository;
}
