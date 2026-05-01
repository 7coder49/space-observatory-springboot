package com.livespace.observatory.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/space")
public class SpaceInfoController {
    private final WebClient webClient;

    public SpaceInfoController(WebClient webClient) {
        this.webClient = webClient;
    }

    @GetMapping("/astronauts")
    public Mono<String> getAstronauts() {
        return webClient.get()
                .uri("http://api.open-notify.org/astros.json")
                .retrieve()
                .bodyToMono(String.class);
    }
}
