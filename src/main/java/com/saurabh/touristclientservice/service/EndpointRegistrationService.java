package com.saurabh.touristclientservice.service;

import jakarta.annotation.PostConstruct;

import lombok.RequiredArgsConstructor;

import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Slf4j

@Service

@RequiredArgsConstructor

public class EndpointRegistrationService {

    private final WebClient webClient;

    @PostConstruct

    public void register(){

        String endpoint=

                "http://localhost:8080/v1/receive-all-temperatures";

        webClient

                .post()

                .uri(
                        "/v1/api-endpoint"
                )

                .bodyValue(

                        Map.of(
                                "endpoint",
                                endpoint
                        )

                )

                .retrieve()

                .bodyToMono(
                        String.class
                )

                .subscribe(

                        response ->

                                log.info(
                                        "REGISTERED {}",
                                        response
                                ),

                        error ->

                                log.error(
                                        "registration failed",
                                        error
                                )

                );

    }

}