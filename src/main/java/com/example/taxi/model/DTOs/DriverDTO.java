package com.example.taxi.model.DTOs;

import lombok.Data;

@Data
public class DriverDTO {

    private String firstName;

    private String lastName;

    private String username;

    private String phoneNumber;

    private float rating;
}
