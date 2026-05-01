package com.livespace.observatory.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.livespace.observatory.client.NasaClient;
import com.livespace.observatory.entity.Asteroid;
import com.livespace.observatory.repository.AsteroidRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class AsteroidService {
    private final AsteroidRepository repository;
    private final NasaClient nasaClient;
    private final ObjectMapper objectMapper;

    public void fetchAndProcessAsteroids() {
        LocalDate today = LocalDate.now();
        nasaClient.getAsteroids(today).subscribe(json -> {
            try {
                JsonNode root = objectMapper.readTree(json);
                JsonNode nearEarthObjects = root.path("near_earth_objects").path(today.toString());
                
                List<Asteroid> asteroids = new ArrayList<>();
                for (JsonNode node : nearEarthObjects) {
                    Asteroid asteroid = mapToEntity(node);
                    asteroids.add(asteroid);
                }
                repository.deleteAll(); // Keep only latest daily feed for simple showcase
                repository.saveAll(asteroids);
            } catch (Exception e) {
                log.error("Error processing asteroids", e);
            }
        });
    }

    public List<Asteroid> getTopHazardous() {
        return repository.findAllByOrderByHazardScoreDesc();
    }

    private Asteroid mapToEntity(JsonNode node) {
        double diameter = node.path("estimated_diameter").path("meters").path("estimated_diameter_max").asDouble();
        double velocity = node.path("close_approach_data").get(0).path("relative_velocity").path("kilometers_per_hour").asDouble();
        double distance = node.path("close_approach_data").get(0).path("miss_distance").path("kilometers").asDouble();
        boolean isHazardous = node.path("is_potentially_hazardous_asteroid").asBoolean();

        // Custom Hazard Score: (Diameter * Velocity) / (Distance / 1,000,000)
        double score = (diameter * velocity) / (distance / 1000000.0);
        if (isHazardous) score *= 1.5;

        return Asteroid.builder()
                .nasaId(node.path("id").asText())
                .name(node.path("name").asText())
                .diameterMin(node.path("estimated_diameter").path("meters").path("estimated_diameter_min").asDouble())
                .diameterMax(diameter)
                .velocity(velocity)
                .distance(distance)
                .isPotentiallyHazardous(isHazardous)
                .hazardScore(score)
                .build();
    }
}
