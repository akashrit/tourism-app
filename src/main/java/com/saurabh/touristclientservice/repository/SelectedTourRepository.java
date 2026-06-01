package com.saurabh.touristclientservice.repository;

import com.saurabh.touristclientservice.entity.SelectedTourEntity;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SelectedTourRepository
        extends JpaRepository<SelectedTourEntity,Long> {

}