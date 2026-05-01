package com.livespace.observatory.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.livespace.observatory.client.SpaceXClient;
import com.livespace.observatory.entity.LaunchCache;
import com.livespace.observatory.repository.LaunchCacheRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class MissionService {
    private final SpaceXClient spaceXClient;
    private final LaunchCacheRepository repository;
    private final ObjectMapper objectMapper;

    public void syncLaunches() {
        spaceXClient.getPastLaunches().subscribe(json -> {
            try {
                JsonNode root = objectMapper.readTree(json);
                List<LaunchCache> launches = new ArrayList<>();
                // Take only last 20 for cache
                for (int i = root.size() - 1; i >= Math.max(0, root.size() - 20); i--) {
                    JsonNode node = root.get(i);
                    launches.add(mapToEntity(node));
                }
                repository.deleteAll();
                repository.saveAll(launches);
            } catch (Exception e) {
                log.error("Error syncing SpaceX launches", e);
            }
        });
    }

    public List<LaunchCache> getRecentLaunches() {
        return repository.findAll();
    }

    private LaunchCache mapToEntity(JsonNode node) {
        return LaunchCache.builder()
                .missionName(node.path("name").asText())
                .rocketId(node.path("rocket").asText())
                .launchDate(LocalDateTime.ofInstant(Instant.ofEpochSecond(node.path("date_unix").asLong()), ZoneId.systemDefault()))
                .details(node.path("details").asText())
                .success(node.path("success").asBoolean())
                .patchImageUrl(node.path("links").path("patch").path("small").asText())
                .build();
    }
}
