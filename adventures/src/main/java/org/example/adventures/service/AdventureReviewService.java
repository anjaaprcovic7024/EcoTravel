package org.example.adventures.service;

import lombok.AllArgsConstructor;
import org.example.adventures.repository.AdventureReviewRepository;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AdventureReviewService {

    private AdventureReviewRepository reviewRepository;
}
