package com.saurabh.touristclientservice.service;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import com.saurabh.touristclientservice.dto.*;

import lombok.RequiredArgsConstructor;

import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

import org.springframework.web.reactive.function.client.WebClient;

import reactor.core.publisher.Flux;

import jakarta.annotation.PostConstruct;

@Slf4j

@Service

@RequiredArgsConstructor

public class TemperatureService {

    private final WebClient webClient;

    private final XmlMapper xmlMapper;

    @PostConstruct

    public void startStream(){

        webClient

                .get()

                .uri("/v1/temperatures")
                .accept(org.springframework.http.MediaType.TEXT_EVENT_STREAM)

                .retrieve()

                .bodyToFlux(String.class)

                .subscribe(this::process);

    }

    private void process(String message) {

        log.info("RAW MESSAGE = {}", message);

        try {
            String xml = message.replace("data:", "").trim();

            TemperaturesResponse response =
                    xmlMapper.readValue(xml, TemperaturesResponse.class);

            response.getTemperature().forEach(t ->
                    log.info("TEMP {} {} {}",
                            t.getPlace(),
                            t.getValue(),
                            t.getGeneratedAt()));
        }
        catch (Exception e) {
            log.error("Parse error for message: {}", message, e);
        }
    }

}