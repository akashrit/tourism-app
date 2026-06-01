package com.saurabh.touristclientservice.config;

import org.springframework.context.annotation.*;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;

@Configuration

public class XmlConfig {

    @Bean

    XmlMapper xmlMapper(){

        return new XmlMapper();

    }

}