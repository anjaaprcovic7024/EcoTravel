package org.example.adventures.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GuideProfileDTO {

    private Long id;
    private String firstName;
    private String lastName;
    private String bio;
    private Double rating;
    private String email;
    private String phone;
}