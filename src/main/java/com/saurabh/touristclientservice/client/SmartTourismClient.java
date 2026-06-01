package com.saurabh.touristclientservice.client;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class SmartTourismClient {

    private final WebClient webClient;

    public Flux<String> getTouristPlaces() {

        return webClient
                .get()
                .uri("/v1/tourist-places")
                .retrieve()
                .bodyToFlux(String.class);

    }

    public Mono<String> selectTour(Integer id) {

        return webClient
                .post()
                .uri("/v1/select-tour/{id}", id)
                .retrieve()
                .bodyToMono(String.class);

    }

    public Flux<String> getSelectedTours() {

        return webClient
                .get()
                .uri("/v1/my-tourist-places")
                .retrieve()
                .bodyToFlux(String.class);

    }

}