package com.livespace.observatory.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class SpaceXClient {
    private final WebClient webClient;

    public SpaceXClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public Mono<String> getUpcomingLaunches() {
        return webClient.get()
                .uri("https://api.spacexdata.com/v4/launches/upcoming")
                .retrieve()
                .bodyToMono(String.class);
    }

    public Mono<String> getPastLaunches() {
        return webClient.get()
                .uri("https://api.spacexdata.com/v4/launches/past")
                .retrieve()
                .bodyToMono(String.class);
    }
}
