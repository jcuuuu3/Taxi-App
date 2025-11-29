package com.example.taxi.controller;

import com.example.taxi.model.DTOs.DriverAuthenticationRequest;
import com.example.taxi.model.DTOs.DriverAuthenticationResponse;
import com.example.taxi.model.DTOs.DriverRegistrationDTO;
import com.example.taxi.model.Location;
import com.example.taxi.model.RideMatcher;
import com.example.taxi.model.Route;
import com.example.taxi.model.Vehicle;
import com.example.taxi.model.rideMatchingDTOs.RideMatchingResponseFromDriver;
import com.example.taxi.service.DriverService;
import com.example.taxi.service.RideMatchingService;
import com.example.taxi.service.RoutingService;
import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Map;
import java.util.Objects;

@RequiredArgsConstructor
@RestController
@RequestMapping("/driver")
public class DriverController {

    private final DriverService driverService;

    private final RoutingService routingService;

    private final RideMatchingService rideMatchingService;

    private final Map<Long, RideMatcher> sharedMap;

    @PostMapping("/register")
    public ResponseEntity<DriverAuthenticationResponse> addDriver(@Valid @RequestBody DriverRegistrationDTO driverRegistrationDTO, BindingResult bindingResult) {
        if(bindingResult.hasErrors()) {
            System.out.println(bindingResult.getFieldError().getDefaultMessage());
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        return ResponseEntity.ok(driverService.register(driverRegistrationDTO));
    }

    @PostMapping("/authenticate")
    public ResponseEntity<DriverAuthenticationResponse> authenticateDriver(@Valid @RequestBody DriverAuthenticationRequest driverAuthenticationRequest, BindingResult bindingResult) {
        if(bindingResult.hasErrors()) {
            System.out.println(bindingResult.getFieldError().getDefaultMessage());
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        return ResponseEntity.ok(driverService.authenticate(driverAuthenticationRequest));
    }

    @PostMapping("/{driverId}/addVehicle")
    public void AddVehicle(@PathVariable Long driverId, @RequestBody Vehicle vehicle) {
        driverService.AddVehicle(driverId, vehicle);
    }

    @MessageMapping("/response")
    public void processDriverRideMatchingResponse(RideMatchingResponseFromDriver response) throws JsonProcessingException {
        RideMatcher matcher = sharedMap.get(response.getRideId());
        rideMatchingService.processRideMatcher(matcher, response.getResponse());
    }

    @PostMapping("/update-location")
    public void updateCurrentLocation(@RequestBody Location location, Principal principal) {
        driverService.updateCurrentLocation(location, principal.getName());
    }


    @GetMapping("/test")
    public ResponseEntity<Route> test() throws JsonProcessingException {
        return ResponseEntity.ok(routingService.getRoute(new Location(51.085748, 71.401396), new Location(51.108921, 71.429787)));
    }

}
