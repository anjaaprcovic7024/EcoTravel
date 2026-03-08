package org.example.adventures.service;

import lombok.AllArgsConstructor;
import org.example.adventures.repository.AdventureRepository;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AdventureService {

    private AdventureRepository adventureRepository;
}
