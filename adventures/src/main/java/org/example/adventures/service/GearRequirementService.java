package org.example.adventures.service;

import lombok.AllArgsConstructor;
import org.example.adventures.repository.GearRequirementRepository;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class GearRequirementService {

    private GearRequirementRepository gearRequirementRepository;
}
