package com.saurabh.touristclientservice.service;

import com.saurabh.touristclientservice.client.SmartTourismClient;

import com.saurabh.touristclientservice.entity.SelectedTourEntity;

import com.saurabh.touristclientservice.repository.SelectedTourRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import reactor.core.publisher.Mono;

@Service

@RequiredArgsConstructor

public class TouristService {

    private final SmartTourismClient client;

    private final SelectedTourRepository repository;

    public Mono<String> selectTour(Integer id){

        repository.save(

                SelectedTourEntity.builder()
                        .tourId(id)
                        .build()

        );

        return client.selectTour(id);

    }

}