package org.example.guides.service;

import lombok.RequiredArgsConstructor;
import org.example.guides.dto.*;
import org.example.guides.model.GuideProfile;
import org.example.guides.repository.GuideProfileRepository;
import org.example.guides.utils.EntityMappers;
import org.example.guides.utils.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GuideProfileService {

    private final GuideProfileRepository guideProfileRepository;
    private final EntityMappers entityMappers;

    @Transactional
    public GuideProfileResponseDTO create(GuideProfileRequestDTO dto) {
        GuideProfile guide = entityMappers.toEntity(dto);
        return entityMappers.toResponseDTO(guideProfileRepository.save(guide));
    }

    public List<GuideProfileResponseDTO> getAll() {
        List<GuideProfileResponseDTO> result = new ArrayList<>();
        for (GuideProfile g : guideProfileRepository.findAll()) {
            result.add(entityMappers.toResponseDTO(g));
        }
        return result;
    }

    public GuideProfileResponseDTO getById(Long id) {
        GuideProfile guide = guideProfileRepository.findById(id).orElseThrow(() -> new NotFoundException("Vodic sa ID " + id + " nije pronadjen"));
        return entityMappers.toResponseDTO(guide);
    }

    @Transactional
    public GuideProfileResponseDTO update(Long id, GuideProfileRequestDTO dto) {
        GuideProfile guide = guideProfileRepository.findById(id).orElseThrow(() -> new NotFoundException("Vodic sa ID " + id + " nije pronadjen"));

        guide.setFirstName(dto.getFirstName());
        guide.setLastName(dto.getLastName());
        guide.setBio(dto.getBio());
        guide.setRating(dto.getRating());
        guide.setEmail(dto.getEmail());
        guide.setPhone(dto.getPhone());

        return entityMappers.toResponseDTO(guideProfileRepository.save(guide));
    }

    @Transactional
    public void delete(Long id) {
        if (!guideProfileRepository.existsById(id)) {
            throw new RuntimeException("Vodic sa ID " + id + " nije pronadjen");
        }
        guideProfileRepository.deleteById(id);
    }

    public List<GuideProfileResponseDTO> filter(Double minRating) {
        List<GuideProfile> guides;

        if (minRating != null) {
            guides = guideProfileRepository.findByRatingAndMinCertifications(minRating, 0);
        } else {
            guides = guideProfileRepository.findAll();
        }

        List<GuideProfileResponseDTO> responseDTOs = new ArrayList<>();
        for (GuideProfile guide : guides) {
            GuideProfileResponseDTO dto = entityMappers.toResponseDTO(guide);
            responseDTOs.add(dto);
        }

        return responseDTOs;
    }

    @Transactional
    public Integer getCertificationCount(Long id) {
        GuideProfile guide = guideProfileRepository.findById(id).orElseThrow(() -> new NotFoundException("Vodic sa ID " + id + " nije pronadjen"));
        return guide.getCertifications() != null ? guide.getCertifications().size() : 0;
    }

    public List<GuideProfileResponseDTO> getGuidesWithActiveCertifications() {
        List<GuideProfile> guides = guideProfileRepository.findGuidesWithActiveCertifications();

        if (guides.isEmpty()) {
            throw new NotFoundException("Nema vodica sa aktivnim sertifikatima");
        }

        return guides.stream()
                .map(entityMappers::toResponseDTO)
                .toList();
    }

    @Transactional
    public Integer getLanguageCount(Long id) {
        GuideProfile guide = guideProfileRepository.findById(id).orElseThrow(() -> new NotFoundException("Vodic sa ID " + id + " nije pronadjen"));
        return guide.getLanguages() != null ? guide.getLanguages().size() : 0;
    }

    public List<GuideProfileResponseDTO> getTopRated() {
        List<GuideProfileResponseDTO> result = new ArrayList<>();
        for (GuideProfile g : guideProfileRepository.findAll()) {
            if (g.getRating() != null) {
                result.add(entityMappers.toResponseDTO(g));
            }
        }
        result.sort((a, b) -> Double.compare(b.getRating(), a.getRating()));
        return result.size() > 3 ? result.subList(0, 3) : result;
    }
}