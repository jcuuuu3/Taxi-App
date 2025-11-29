package com.example.taxi.controller;

import com.example.taxi.model.DTOs.RideCreationDTO;
import com.example.taxi.model.DTOs.RideDTO;
import com.example.taxi.service.RideService;
import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.text.SimpleDateFormat;
import java.util.Date;

@RestController
@RequestMapping("/ride")
@RequiredArgsConstructor
public class RideController {


    private final RideService rideService;

    @PostMapping("/create")
    public ResponseEntity<RideDTO> createRide(@RequestBody RideCreationDTO rideCreationDTO, Principal principal) throws JsonProcessingException {
        return ResponseEntity.ok(rideService.createRide(rideCreationDTO, principal.getName()));
    }

}
