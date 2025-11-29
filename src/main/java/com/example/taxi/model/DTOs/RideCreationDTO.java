package com.example.taxi.model.DTOs;

import lombok.Data;

@Data
public class RideCreationDTO {

    private Double pickUpLongitude;
    private Double pickUpLatitude;

    private Double dropOffLongitude;
    private Double dropOffLatitude;

}
