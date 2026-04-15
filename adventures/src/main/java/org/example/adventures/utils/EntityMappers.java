package org.example.adventures.utils;

import org.example.adventures.dto.*;
import org.example.adventures.model.*;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class EntityMappers {

    public AdventureResponseDTO toResponseDTO(Adventure adventure) {
        AdventureResponseDTO dto = new AdventureResponseDTO();
        dto.setId(adventure.getId());
        dto.setTitle(adventure.getTitle());
        dto.setDescription(adventure.getDescription());
        dto.setDifficultyLevel(adventure.getDifficultyLevel());
        dto.setBasePrice(adventure.getBasePrice());
        if (adventure.getCategory() != null) {
            dto.setCategoryName(adventure.getCategory().getName());
        }
        return dto;
    }

    public Adventure toEntity(AdventureRequestDTO dto) {
        Adventure adventure = new Adventure();
        adventure.setTitle(dto.getTitle());
        adventure.setDescription(dto.getDescription());
        adventure.setDifficultyLevel(dto.getDifficultyLevel());
        adventure.setBasePrice(dto.getBasePrice());
        return adventure;
    }

    public AdventureCategoryResponseDTO toResponseDTO(AdventureCategory category) {
        AdventureCategoryResponseDTO dto = new AdventureCategoryResponseDTO();
        dto.setId(category.getId());
        dto.setName(category.getName());
        dto.setDescription(category.getDescription());
        return dto;
    }

    public AdventureCategory toEntity(AdventureCategoryRequestDTO dto) {
        AdventureCategory category = new AdventureCategory();
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
        return category;
    }

    public AdventureReviewResponseDTO toResponseDTO(AdventureReview review) {
        AdventureReviewResponseDTO dto = new AdventureReviewResponseDTO();
        dto.setId(review.getId());
        dto.setRating(review.getRating());
        dto.setComment(review.getComment());
        dto.setCreatedAt(review.getCreatedAt());
        return dto;
    }

    public AdventureReview toEntity(AdventureReviewRequestDTO dto) {
        AdventureReview review = new AdventureReview();
        review.setRating(dto.getRating());
        review.setComment(dto.getComment());
        review.setCreatedAt(LocalDateTime.now());
        return review;
    }

    public GearRequirementResponseDTO toResponseDTO(GearRequirement gear) {
        GearRequirementResponseDTO dto = new GearRequirementResponseDTO();
        dto.setId(gear.getId());
        dto.setItemName(gear.getItemName());
        dto.setIsMandatory(gear.getIsMandatory());
        return dto;
    }

    public GearRequirement toEntity(GearRequirementRequestDTO dto) {
        GearRequirement gear = new GearRequirement();
        gear.setItemName(dto.getItemName());
        gear.setIsMandatory(dto.getIsMandatory());
        return gear;
    }

    public TimeSlotResponseDTO toResponseDTO(TimeSlot timeSlot) {
        TimeSlotResponseDTO dto = new TimeSlotResponseDTO();
        dto.setId(timeSlot.getId());
        dto.setStartTime(timeSlot.getStartTime());
        dto.setEndTime(timeSlot.getEndTime());
        dto.setMaxParticipants(timeSlot.getMaxParticipants());
        dto.setCurrentOccupancy(timeSlot.getCurrentOccupancy());
        return dto;
    }

    public TimeSlot toEntity(TimeSlotRequestDTO dto) {
        TimeSlot timeSlot = new TimeSlot();
        timeSlot.setStartTime(dto.getStartTime());
        timeSlot.setEndTime(dto.getEndTime());
        timeSlot.setMaxParticipants(dto.getMaxParticipants());
        timeSlot.setCurrentOccupancy(dto.getCurrentOccupancy());
        return timeSlot;
    }
}