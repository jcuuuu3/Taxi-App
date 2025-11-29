package com.example.taxi.service;

import com.example.taxi.config.JwtService;
import com.example.taxi.mappers.DriverMapper;
import com.example.taxi.model.DTOs.DriverAuthenticationRequest;
import com.example.taxi.model.DTOs.DriverAuthenticationResponse;

import com.example.taxi.model.DTOs.DriverRegistrationDTO;
import com.example.taxi.model.Driver;
import com.example.taxi.model.Location;
import com.example.taxi.model.Vehicle;
import com.example.taxi.model.enums.Roles;
import com.example.taxi.repository.DriverRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.Principal;

@Service
@RequiredArgsConstructor
public class DriverService {

    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final DriverMapper driverMapper;
    private final DriverRepository driverRepository;
    private final PasswordEncoder passwordEncoder;

    public DriverAuthenticationResponse register(DriverRegistrationDTO driverRegistrationDTO) {
        Driver driver = driverMapper.driverRegistrationDTOtoDriver(driverRegistrationDTO);
        driver.setPassword(passwordEncoder.encode(driver.getPassword()));
        driver.setRole(Roles.ROLE_RIDER);
        driverRepository.save(driver);

        var jwtToken = jwtService.generateToken(driver);
        return DriverAuthenticationResponse.builder()
                .token(jwtToken)
                .build();
    }

    public DriverAuthenticationResponse authenticate(DriverAuthenticationRequest driverAuthenticationRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        driverAuthenticationRequest.getUsername(),
                        driverAuthenticationRequest.getPassword()
                )
        );
        Driver driver = driverRepository.findByUsername(driverAuthenticationRequest.getUsername())
                .orElseThrow();
        var jwtToken = jwtService.generateToken(driver);
        return DriverAuthenticationResponse.builder()
                .token(jwtToken)
                .build();
    }

    public void updateCurrentLocation(Location location, String username) {
        System.out.println(username);
        Driver driver = driverRepository.findByUsername(username).orElseThrow(RuntimeException::new);
        driver.setCurrentLocation(location);
        driverRepository.save(driver);
    }

    public void AddVehicle(Long driverId, Vehicle vehicle) {
        Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new RuntimeException("Driver not found"));
        driver.setVehicle(vehicle);
        driverRepository.save(driver);
    }
}
