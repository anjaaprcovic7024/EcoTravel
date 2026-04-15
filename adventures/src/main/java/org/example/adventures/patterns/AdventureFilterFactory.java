package org.example.adventures.patterns;

import org.example.adventures.model.Adventure;
import org.springframework.stereotype.Component;

import java.util.function.Predicate;

@Component
public class AdventureFilterFactory {

    public Predicate<Adventure> createDifficultyFilter(String difficulty) {
        if (difficulty == null) return adventure -> true;
        return adventure -> adventure.getDifficultyLevel().equalsIgnoreCase(difficulty);
    }

    public Predicate<Adventure> createPriceFilter(Double maxPrice) {
        if (maxPrice == null) return adventure -> true;
        return adventure -> adventure.getBasePrice() <= maxPrice;
    }

    public Predicate<Adventure> createCombinedFilter(String difficulty, Double maxPrice) {
        return createDifficultyFilter(difficulty).and(createPriceFilter(maxPrice));
    }
}