package org.example.adventures.service;

import lombok.AllArgsConstructor;
import org.example.adventures.repository.TimeSlotRepository;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class TimeSlotService {

    private TimeSlotRepository timeSlotRepository;
}
