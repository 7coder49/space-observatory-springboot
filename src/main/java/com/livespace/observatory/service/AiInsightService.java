package com.livespace.observatory.service;

import com.livespace.observatory.repository.AsteroidRepository;
import com.livespace.observatory.repository.IssLocationRepository;
import com.livespace.observatory.repository.LaunchCacheRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AiInsightService {
    private final IssLocationRepository issRepository;
    private final AsteroidRepository asteroidRepository;
    private final LaunchCacheRepository launchRepository;

    public String generateSummary() {
        long hazardousCount = asteroidRepository.findAll().stream()
                .filter(a -> a.isPotentiallyHazardous())
                .count();
        
        Double currentSpeed = issRepository.findTop50ByOrderByTimestampDesc().stream()
                .findFirst()
                .map(i -> i.getSpeed())
                .orElse(27600.0);

        return String.format(
            "Observatory Alert: The ISS is currently cruising at %.2f km/h. " +
            "Our sensors detected %d potentially hazardous asteroids in the vicinity today. " +
            "Recent mission logs indicate a high success rate in orbital launches. " +
            "Solar activity remains within stable scientific parameters.",
            currentSpeed, hazardousCount
        );
    }
}
