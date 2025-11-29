package com.example.taxi.controller;

import com.example.taxi.model.DTOs.RiderAuthenticationRequest;
import com.example.taxi.model.DTOs.RiderAuthenticationResponse;
import com.example.taxi.model.DTOs.RiderRegistrationDTO;
import com.example.taxi.repository.RiderRepository;
import com.example.taxi.service.RiderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/rider")
@RequiredArgsConstructor
public class RiderController {

    private final RiderService riderService;

    private final RiderRepository riderRepository;

    @PostMapping("/register")
    public ResponseEntity<RiderAuthenticationResponse> addDriver(@Valid @RequestBody RiderRegistrationDTO riderRegistrationDTO, BindingResult bindingResult) {
        if(bindingResult.hasErrors()) {
            System.out.println(bindingResult.getFieldError().getDefaultMessage());
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        return ResponseEntity.ok(riderService.register(riderRegistrationDTO));
    }

    @PostMapping("/authenticate")
    public ResponseEntity<RiderAuthenticationResponse> authenticateDriver(@Valid @RequestBody RiderAuthenticationRequest riderAuthenticationRequest, BindingResult bindingResult) {
        if(bindingResult.hasErrors()) {
            System.out.println(bindingResult.getFieldError().getDefaultMessage());
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        return ResponseEntity.ok(riderService.authenticate(riderAuthenticationRequest));
    }
}
