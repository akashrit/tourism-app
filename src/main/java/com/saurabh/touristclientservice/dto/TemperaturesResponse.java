package com.saurabh.touristclientservice.dto;

import lombok.Data;

import java.util.List;

import com.fasterxml.jackson.dataformat.xml.annotation.*;

@Data

@JacksonXmlRootElement(localName = "temperatures")

public class TemperaturesResponse {

    @JacksonXmlElementWrapper(useWrapping = false)

    @JacksonXmlProperty(localName = "temperature")

    private List<TemperatureDto> temperature;

}