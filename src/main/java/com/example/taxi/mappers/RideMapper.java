package com.example.taxi.mappers;

import com.example.taxi.model.DTOs.RideCreationDTO;
import com.example.taxi.model.Location;
import com.example.taxi.model.Ride;
import org.springframework.stereotype.Component;

@Component
public class RideMapper {

    public Ride RideCreationDTOtoRide(RideCreationDTO rideCreationDTO) {
        Ride ride = new Ride();
        Location location1 = new Location(rideCreationDTO.getPickUpLatitude(), rideCreationDTO.getPickUpLongitude());
        Location location2 = new Location(rideCreationDTO.getDropOffLatitude(), rideCreationDTO.getDropOffLongitude());
        ride.setPickupLocation(location1);
        ride.setDropOffLocation(location2);
        return ride;
    }
}
