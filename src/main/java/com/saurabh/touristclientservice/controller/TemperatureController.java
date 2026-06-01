package com.saurabh.touristclientservice.controller;

import lombok.extern.slf4j.Slf4j;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.net.InetAddress;

import java.nio.charset.StandardCharsets;

import java.util.Base64;

@Slf4j

@RestController

@RequestMapping("/v1")

public class TemperatureController {

    @PostMapping(
            "/receive-all-temperatures"
    )

    public ResponseEntity<String> receive(

            @RequestHeader(
                    value="Authorization",
                    required=false
            )
            String auth,

            @RequestBody
            String body

    ) throws Exception {

        String hostname=
                InetAddress
                        .getLocalHost()
                        .getHostName();

        String expected=

                Base64
                        .getEncoder()

                        .encodeToString(

                                hostname
                                        .getBytes(
                                                StandardCharsets.UTF_8
                                        )

                        );

        if(auth==null ||
                !auth.equals(expected)){

            return ResponseEntity
                    .status(401)
                    .body("Unauthorized");

        }

        log.info(
                "RECEIVED {}",
                body
        );

        return ResponseEntity.ok(
                "success"
        );

    }

}