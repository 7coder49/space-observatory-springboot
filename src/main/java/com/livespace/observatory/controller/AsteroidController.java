package com.livespace.observatory.controller;

import com.livespace.observatory.entity.Asteroid;
import com.livespace.observatory.service.AsteroidService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/asteroids")
@RequiredArgsConstructor
public class AsteroidController {
    private final AsteroidService asteroidService;

    @GetMapping("/risk-feed")
    public List<Asteroid> getRiskFeed() {
        return asteroidService.getTopHazardous();
    }
}
