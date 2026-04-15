package org.example.guides.utils;

import org.example.guides.dto.*;
import org.example.guides.model.*;
import org.springframework.stereotype.Component;

@Component
public class EntityMappers {

    public GuideProfileResponseDTO toResponseDTO(GuideProfile guide) {
        GuideProfileResponseDTO dto = new GuideProfileResponseDTO();
        dto.setId(guide.getId());
        dto.setFirstName(guide.getFirstName());
        dto.setLastName(guide.getLastName());
        dto.setBio(guide.getBio());
        dto.setRating(guide.getRating());
        dto.setEmail(guide.getEmail());
        dto.setPhone(guide.getPhone());
        return dto;
    }

    public GuideProfile toEntity(GuideProfileRequestDTO dto) {
        GuideProfile guide = new GuideProfile();
        guide.setFirstName(dto.getFirstName());
        guide.setLastName(dto.getLastName());
        guide.setBio(dto.getBio());
        guide.setRating(dto.getRating());
        guide.setEmail(dto.getEmail());
        guide.setPhone(dto.getPhone());
        return guide;
    }

    public CertificationResponseDTO toResponseDTO(Certification certification) {
        CertificationResponseDTO dto = new CertificationResponseDTO();
        dto.setId(certification.getId());
        dto.setName(certification.getName());
        dto.setIssuingBody(certification.getIssuingBody());
        dto.setExpiryDate(certification.getExpiryDate());
        return dto;
    }

    public Certification toEntity(CertificationRequestDTO dto) {
        Certification cert = new Certification();
        cert.setName(dto.getName());
        cert.setIssuingBody(dto.getIssuingBody());
        cert.setExpiryDate(dto.getExpiryDate());
        return cert;
    }

    public LanguageResponseDTO toResponseDTO(Language language) {
        LanguageResponseDTO dto = new LanguageResponseDTO();
        dto.setId(language.getId());
        dto.setLanguageName(language.getLanguageName());
        dto.setLanguageCode(language.getLanguageCode());
        return dto;
    }

    public Language toEntity(LanguageRequestDTO dto) {
        Language language = new Language();
        language.setLanguageName(dto.getLanguageName());
        language.setLanguageCode(dto.getLanguageCode());
        return language;
    }
}