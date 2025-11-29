package com.example.taxi.service;

import com.example.taxi.model.*;
import com.example.taxi.model.DTOs.RideDTO;
import com.example.taxi.model.enums.RideStatus;
import com.example.taxi.model.rideMatchingDTOs.RideMatchingInfoToRider;
import com.example.taxi.model.rideMatchingDTOs.RideMatchingRequestToDriver;
import com.example.taxi.repository.DriverRepository;
import com.example.taxi.repository.RideRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.*;

import static java.lang.Math.*;


@Service
@RequiredArgsConstructor
public class RideMatchingService {

    private final RoutingService routingService;
    private final DriverRepository driverRepository;
    private final SimpMessagingTemplate messagingTemplate;
    private final Map<Long, RideMatcher> sharedMap;
    private final RideRepository rideRepository;

    public void changeRideStatusById(Long rideId, RideStatus newStatus) {
        Ride ride = rideRepository.findById(rideId).orElseThrow(RuntimeException::new);
        ride.setRideStatus(newStatus);
        rideRepository.save(ride);
    }

    public Double calculateNaiveDistance(Location start, Location end) {
        return sqrt(pow(start.getLatitude() - end.getLatitude(), 2) + pow(start.getLongitude() - end.getLongitude(), 2));
    }

    public PriorityQueue<DriverMatch> getNearbyDrivers(Location location) {
        PriorityQueue<DriverMatch> result = new PriorityQueue<DriverMatch>(Collections.reverseOrder());
        List<DriverMatch> list = new ArrayList<>();
        for (Driver driver : driverRepository.findAll()) {
            Double distance = calculateNaiveDistance(location, driver.getCurrentLocation());
            list.add(new DriverMatch(driver.getUsername(), distance));
        }
        Collections.sort(list);
        for(int i = 0; i < min(list.size(), 10); i++) {
            result.add(list.get(i));
        }
        return result;
    }

    public RideMatcher createRideMatcher(String riderUsername, Location startLocation, Location endLocation, Long rideId) {
        RideMatcher rideMatcher = new RideMatcher();
        rideMatcher.setDrivers(getNearbyDrivers(startLocation));
        rideMatcher.setDropoffLocation(endLocation);
        rideMatcher.setPickUpLocation(startLocation);
        rideMatcher.setRiderUsername(riderUsername);
        rideMatcher.setRideId(rideId);
        return rideMatcher;
    }

    public void processRideMatcher(RideMatcher matcher, String driverResponse) throws JsonProcessingException {
        String riderUsername = matcher.getRiderUsername();

        if(Objects.equals(driverResponse, "accept")) {
            RideMatchingInfoToRider infoToRider = new RideMatchingInfoToRider("accepted", "");
            messagingTemplate.convertAndSendToUser(riderUsername, "/queue/ride-matching", infoToRider);
            sharedMap.remove(matcher.getRideId());
            changeRideStatusById(matcher.getRideId(), RideStatus.ACCEPTED);
            return;
        }
        DriverMatch driverMatch = matcher.getDrivers().poll();
        if(driverMatch == null) {
            RideMatchingInfoToRider infoToRider = new RideMatchingInfoToRider("rejected", "");
            messagingTemplate.convertAndSendToUser(riderUsername, "/queue/ride-matching", infoToRider);
            sharedMap.remove(matcher.getRideId());
            changeRideStatusById(matcher.getRideId(), RideStatus.CANCELLED);
            return;
        }
        String driverUsername = driverMatch.getUsername();

        Route route = routingService.getRoute(matcher.getPickUpLocation(), matcher.getDropoffLocation());

        RideMatchingRequestToDriver requestToDriver = RideMatchingRequestToDriver.builder()
                .rideId(matcher.getRideId())
                .riderUsername(riderUsername)
                .pickUpLocation(matcher.getPickUpLocation())
                .duration(route.getDuration())
                .distance(route.getDistance())
                .dropoffLocation(matcher.getDropoffLocation())
                .build();
        RideMatchingInfoToRider infoToRider = new RideMatchingInfoToRider("pending", driverUsername);

        messagingTemplate.convertAndSendToUser(driverUsername, "/queue/ride-matching", requestToDriver);
        messagingTemplate.convertAndSendToUser(riderUsername, "/queue/ride-matching", infoToRider);

        changeRideStatusById(matcher.getRideId(), RideStatus.PENDING);
    }
}
