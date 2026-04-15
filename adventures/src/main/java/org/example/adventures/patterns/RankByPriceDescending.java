package org.example.adventures.patterns;

import org.example.adventures.dto.AdventureResponseDTO;
import org.springframework.stereotype.Component;
import java.util.Comparator;
import java.util.List;

@Component("byPriceDesc")
public class RankByPriceDescending implements AdventureRankingStrategy {
    @Override
    public List<AdventureResponseDTO> rank(List<AdventureResponseDTO> adventures) {
        adventures.sort(Comparator.comparingDouble(AdventureResponseDTO::getBasePrice).reversed());
        return adventures;
    }
}