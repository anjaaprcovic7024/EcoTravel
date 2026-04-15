package org.example.adventures.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AdventureReviewResponseDTO {

    private Long id;
    @Schema(description = "Ocena od 1 do 5", example = "5", minimum = "1", maximum = "5")
    private Integer rating;
    @Schema(description = "Tekstualni komentar", example = "Odlicno iskustvo!")
    private String comment;
    private LocalDateTime createdAt;
}