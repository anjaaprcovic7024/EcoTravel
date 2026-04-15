package org.example.adventures.service;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.example.adventures.dto.AdventureRequestDTO;
import org.example.adventures.dto.AdventureResponseDTO;
import org.example.adventures.model.Adventure;
import org.example.adventures.model.AdventureCategory;
import org.example.adventures.model.AdventureReview;
import org.example.adventures.model.TimeSlot;
import org.example.adventures.patterns.AdventureFilterFactory;
import org.example.adventures.patterns.AdventureRankingStrategy;
import org.example.adventures.repository.AdventureCategoryRepository;
import org.example.adventures.repository.AdventureRepository;
import org.example.adventures.utils.EntityMappers;
import org.example.adventures.utils.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
public class AdventureService {

    private final AdventureRepository adventureRepository;
    private final AdventureCategoryRepository categoryRepository;
    private final EntityMappers entityMappers;
    private final AdventureFilterFactory filterFactory;
    private final Map<String, AdventureRankingStrategy> rankingStrategies;

    @Transactional
    public AdventureResponseDTO create(AdventureRequestDTO dto) {
        Adventure adventure = entityMappers.toEntity(dto);
        AdventureCategory category = categoryRepository.findById(dto.getCategoryId()).orElseThrow(() -> new NotFoundException("Category not found"));
        adventure.setCategory(category);

        return entityMappers.toResponseDTO(adventureRepository.save(adventure));
    }

    @Transactional
    public List<AdventureResponseDTO> getAll() {
        return StreamSupport.stream(adventureRepository.findAll().spliterator(), false)
                .map(entityMappers::toResponseDTO)
                .toList();
    }

    @Transactional
    public AdventureResponseDTO getById(Long id) {
        Adventure adventure = adventureRepository.findById(id).orElseThrow(() -> new NotFoundException("Adventure not found"));

        return entityMappers.toResponseDTO(adventure);
    }

    @Transactional
    public AdventureResponseDTO update(Long id, AdventureRequestDTO dto) {
        Adventure adventure = adventureRepository.findById(id).orElseThrow(() -> new NotFoundException("Adventure not found"));
        adventure.setTitle(dto.getTitle());
        adventure.setDescription(dto.getDescription());
        adventure.setDifficultyLevel(dto.getDifficultyLevel());
        adventure.setBasePrice(dto.getBasePrice());

        if (dto.getCategoryId() != null) {
            AdventureCategory category = categoryRepository.findById(dto.getCategoryId()).orElseThrow(() -> new NotFoundException("Category not found"));
            adventure.setCategory(category);
        }

        return entityMappers.toResponseDTO(adventureRepository.save(adventure));
    }

    @Transactional
    public void delete(Long id) {
        if (!adventureRepository.existsById(id)) {
            throw new NotFoundException("Adventure not found");
        }
        adventureRepository.deleteById(id);
    }

    public List<AdventureResponseDTO> filter(String difficulty, Double maxPrice) {
        Predicate<Adventure> combinedFilter = filterFactory.createCombinedFilter(difficulty, maxPrice);

        List<AdventureResponseDTO> result = new ArrayList<>();

        for (Adventure adventure : adventureRepository.findAll()) {
            if (combinedFilter.test(adventure)) {
                result.add(entityMappers.toResponseDTO(adventure));
            }
        }

        return result;
    }

    public List<AdventureResponseDTO> getFilteredAndRanked(String difficulty, Double maxPrice, String sortBy) {
        List<AdventureResponseDTO> filtered = filter(difficulty, maxPrice);
        AdventureRankingStrategy strategy = rankingStrategies.getOrDefault(sortBy, rankingStrategies.get("byPriceAsc"));
        return strategy.rank(filtered);
    }

    @Transactional
    public Double getAverageRating(Long id) {

        Adventure adventure = adventureRepository.findById(id).orElseThrow(() -> new NotFoundException("Adventure not found"));

        List<AdventureReview> reviews = adventure.getReviews();

        if (reviews == null || reviews.isEmpty()) {
            return 0.0;
        }

        int sum = 0;

        for (AdventureReview r : reviews) {
            sum += r.getRating();
        }

        return (double) sum / reviews.size();
    }

    @Transactional
    public Integer getAvailableSpots(Long id) {

        Adventure adventure = adventureRepository.findById(id).orElseThrow(() -> new NotFoundException("Adventure not found"));

        List<TimeSlot> slots = adventure.getTimeSlots();

        if (slots == null || slots.isEmpty()) {
            return 0;
        }

        int total = 0;

        for (TimeSlot ts : slots) {
            total += (ts.getMaxParticipants() - ts.getCurrentOccupancy());
        }

        return total;
    }

    public List<AdventureResponseDTO> getByMinAverageRating(Double minAvgRating) {
        if (minAvgRating == null || minAvgRating < 0 || minAvgRating > 5) {
            throw new IllegalArgumentException("Minimalna ocena mora biti između 0 i 5");
        }

        List<Adventure> adventures = adventureRepository.findByMinAverageRating(minAvgRating);

        if (adventures.isEmpty()) {
            throw new NotFoundException("Nema avantura sa prosečnom ocenom >= " + minAvgRating);
        }

        List<AdventureResponseDTO> result = new ArrayList<>();

        for (Adventure adventure : adventures) {
            result.add(entityMappers.toResponseDTO(adventure));
        }

        return result;
    }
}
