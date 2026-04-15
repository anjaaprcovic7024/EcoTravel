package org.example.adventures.patterns;

import org.example.adventures.dto.AdventureResponseDTO;
import java.util.List;

public interface AdventureRankingStrategy {
    List<AdventureResponseDTO> rank(List<AdventureResponseDTO> adventures);
}