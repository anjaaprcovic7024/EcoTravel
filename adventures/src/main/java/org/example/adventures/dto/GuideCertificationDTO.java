package org.example.adventures.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GuideCertificationDTO {
    private Long id;
    private String name;
    private String issuingBody;
    private String expiryDate;
}