package com.example.taxi.mappers;

import com.example.taxi.model.DTOs.RiderRegistrationDTO;
import com.example.taxi.model.Rider;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class RiderMapper {

    public Rider RiderRegistrationDTOtoRider(RiderRegistrationDTO dto) {
        Rider rider = new Rider();
        rider.setFirstName(dto.getFirstName());
        rider.setLastName(dto.getLastName());
        rider.setUsername(dto.getUsername());
        rider.setPhoneNumber(dto.getPhoneNumber());
        rider.setPassword(dto.getPassword());
        return rider;
    }
}
