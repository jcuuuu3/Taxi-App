package com.example.taxi.service;

import com.example.taxi.config.JwtService;
import com.example.taxi.mappers.RideMapper;
import com.example.taxi.model.DTOs.RideCreationDTO;
import com.example.taxi.model.DTOs.RideDTO;
import com.example.taxi.model.Ride;
import com.example.taxi.model.RideMatcher;
import com.example.taxi.model.Rider;
import com.example.taxi.model.enums.RideStatus;
import com.example.taxi.repository.RideRepository;
import com.example.taxi.repository.RiderRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class RideService {

    private final RiderRepository riderRepository;
    private final RideRepository rideRepository;
    private final RideMapper rideMapper;
    private final RideMatchingService rideMatchingService;
    private final Map<Long, RideMatcher> sharedMap;



    public RideDTO createRide(RideCreationDTO rideCreationDTO, String riderUsername) throws JsonProcessingException {
        Rider rider = riderRepository.findByUsername(riderUsername).orElseThrow();
        Ride ride = rideMapper.RideCreationDTOtoRide(rideCreationDTO);
        ride.setRider(rider);
        ride.setRideStatus(RideStatus.CREATED);
        ride.setCreationTime(LocalDateTime.now());
        rideRepository.save(ride);

        RideMatcher rideMatcher = rideMatchingService.createRideMatcher(rider.getUsername(), ride.getPickupLocation(), ride.getDropOffLocation(), ride.getId());
        sharedMap.put(ride.getId(), rideMatcher);
        rideMatchingService.processRideMatcher(rideMatcher, "");

        return RideDTO.builder()
                .rideId(ride.getId())
                .rideStatus(ride.getRideStatus().name())
                .build();
    }
}
