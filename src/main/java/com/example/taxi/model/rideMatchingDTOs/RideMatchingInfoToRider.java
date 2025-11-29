package com.example.taxi.model.rideMatchingDTOs;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RideMatchingInfoToRider {
    private String rideStatus;
    private String driverUsername;
}
