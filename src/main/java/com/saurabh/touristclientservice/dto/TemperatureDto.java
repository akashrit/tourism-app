package com.saurabh.touristclientservice.dto;

import com.fasterxml.jackson.dataformat.xml.annotation.*;

import lombok.Data;

@Data

public class TemperatureDto {

    @JacksonXmlProperty(localName = "place_id")
    private Integer placeId;

    private String place;

    private Double value;

    @JacksonXmlProperty(localName = "generated_at")
    private String generatedAt;

}