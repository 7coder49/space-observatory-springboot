package com.livespace.observatory.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import java.time.LocalDate;

@Component
public class NasaClient {
    private final WebClient webClient;
    
    @Value("${nasa.api.key}")
    private String apiKey;

    public NasaClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public Mono<String> getAsteroids(LocalDate date) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("https")
                        .host("api.nasa.gov")
                        .path("/neo/rest/v1/feed")
                        .queryParam("start_date", date.toString())
                        .queryParam("end_date", date.toString())
                        .queryParam("api_key", apiKey)
                        .build())
                .retrieve()
                .bodyToMono(String.class);
    }

    public Mono<String> getMarsPhotos(String rover, int sol) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("https")
                        .host("api.nasa.gov")
                        .path("/mars-photos/api/v1/rovers/" + rover + "/photos")
                        .queryParam("sol", sol)
                        .queryParam("api_key", apiKey)
                        .build())
                .retrieve()
                .bodyToMono(String.class);
    }

    public Mono<String> getApotd() {
        return webClient.get()
                .uri("https://api.nasa.gov/planetary/apod?api_key=" + apiKey)
                .retrieve()
                .bodyToMono(String.class);
    }
}
