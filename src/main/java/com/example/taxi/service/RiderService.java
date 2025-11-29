package com.example.taxi.service;

import com.example.taxi.config.JwtService;
import com.example.taxi.mappers.RiderMapper;
import com.example.taxi.model.DTOs.RiderAuthenticationRequest;
import com.example.taxi.model.DTOs.RiderAuthenticationResponse;
import com.example.taxi.model.DTOs.RiderRegistrationDTO;
import com.example.taxi.model.Rider;
import com.example.taxi.model.enums.Roles;
import com.example.taxi.repository.RiderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RiderService {

    private final RiderRepository riderRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final RiderMapper riderMapper;
    private final AuthenticationManager authenticationManager;

    public RiderAuthenticationResponse register(RiderRegistrationDTO dto) {
        Rider rider = riderMapper.RiderRegistrationDTOtoRider(dto);
        rider.setPassword(passwordEncoder.encode(rider.getPassword()));
        rider.setRole(Roles.ROLE_RIDER);
        riderRepository.save(rider);

        var jwtToken = jwtService.generateToken(rider);
        return RiderAuthenticationResponse.builder()
                .token(jwtToken)
                .build();
    }

    public RiderAuthenticationResponse authenticate(RiderAuthenticationRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );
        Rider rider = riderRepository.findByUsername(request.getUsername())
                .orElseThrow();
        var jwtToken = jwtService.generateToken(rider);
        return RiderAuthenticationResponse.builder()
                .token(jwtToken)
                .build();
    }
}
