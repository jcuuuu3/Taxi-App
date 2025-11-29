package com.example.taxi.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @OneToOne(mappedBy = "vehicle")
    private Driver driver;

    private String plateNumber;

    private String model;

    private String color;
}
