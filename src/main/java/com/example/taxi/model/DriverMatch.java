package com.example.taxi.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DriverMatch implements Comparable<DriverMatch> {

    private String username;
    private Double distance;

    @Override
    public int compareTo(DriverMatch o) {
        return Double.compare(this.distance, o.distance);
    }
}
