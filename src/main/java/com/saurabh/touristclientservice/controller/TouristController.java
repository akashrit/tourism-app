package com.saurabh.touristclientservice.controller;

import com.saurabh.touristclientservice.client.SmartTourismClient;
import com.saurabh.touristclientservice.service.TouristService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class TouristController {

    private final SmartTourismClient client;
    private final TouristService touristService;

    @GetMapping("/cities")
    public Flux<String> cities() {

        return client.getTouristPlaces();

    }

    @PostMapping("/cities/{id}")

    public Mono<String> selectCity(
            @PathVariable Integer id) {

        return touristService
                .selectTour(id);

    }

    @GetMapping("/cities/selected")

    public Flux<String> selected() {

        return client.getSelectedTours();

    }

}