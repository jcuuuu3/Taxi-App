package com.example.taxi.model;

import com.example.taxi.model.enums.RideStatus;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
public class Ride {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "riderId")
    private Rider rider;

    @ManyToOne
    @JoinColumn(name = "driverId")
    private Driver driver;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "latitude", column = @Column(name = "pickUpLatitude")),
            @AttributeOverride(name = "longitude", column = @Column(name = "pickUpLongitude"))
    })
    private Location pickupLocation;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "latitude", column = @Column(name = "dropOffLatitude")),
            @AttributeOverride(name = "longitude", column = @Column(name = "dropOffLongitude"))
    })
    private Location dropOffLocation;

    private LocalDateTime creationTime;

    private LocalDateTime finishTime;

    @Enumerated(EnumType.STRING)
    private RideStatus rideStatus;
}


