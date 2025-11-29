package com.example.taxi.model;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

@Data
@Embeddable
@AllArgsConstructor
@NoArgsConstructor
public class Location {

    private Double latitude;

    private Double longitude;

}
