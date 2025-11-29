package com.example.taxi.model.rideMatchingDTOs;

import com.example.taxi.model.DTOs.RideDTO;
import com.example.taxi.model.Location;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RideMatchingRequestToDriver {
    private Long rideId;
    private String riderUsername;
    private Float distance;
    private Float duration;
    private Location dropoffLocation;
    private Location pickUpLocation;
}
