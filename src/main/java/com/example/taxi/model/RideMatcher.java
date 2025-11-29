package com.example.taxi.model;

import lombok.Data;

import java.util.PriorityQueue;

@Data
public class RideMatcher {

    private Long rideId;
    private String riderUsername;
    private Location dropoffLocation;
    private Location pickUpLocation;
    private PriorityQueue<DriverMatch> drivers;
}
