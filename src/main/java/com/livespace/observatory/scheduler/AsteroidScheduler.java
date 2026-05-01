package com.livespace.observatory.scheduler;

import com.livespace.observatory.service.AsteroidService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AsteroidScheduler {
    private final AsteroidService asteroidService;

    @Scheduled(cron = "0 0 1 * * ?") // Daily at 1 AM
    public void refreshAsteroids() {
        asteroidService.fetchAndProcessAsteroids();
    }
}
