package com.livespace.observatory.client;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class IssClient {
    private final WebClient webClient;

    public IssClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public Mono<IssResponse> getIssLocation() {
        return webClient.get()
                .uri("http://api.open-notify.org/iss-now.json")
                .retrieve()
                .bodyToMono(IssResponse.class);
    }

    @Data
    public static class IssResponse {
        private String message;
        private Long timestamp;
        @JsonProperty("iss_position")
        private Position position;

        @Data
        public static class Position {
            private String latitude;
            private String longitude;
        }
    }
}
