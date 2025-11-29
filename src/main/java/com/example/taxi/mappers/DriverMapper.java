package com.example.taxi.mappers;


import com.example.taxi.model.DTOs.DriverDTO;
import com.example.taxi.model.DTOs.DriverRegistrationDTO;
import com.example.taxi.model.Driver;
import com.example.taxi.model.enums.Roles;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.beans.Encoder;

@Component
public class DriverMapper {

    public Driver driverRegistrationDTOtoDriver(DriverRegistrationDTO dto) {
        Driver driver = new Driver();
        driver.setFirstName(dto.getFirstName());
        driver.setLastName(dto.getLastName());
        driver.setUsername(dto.getUsername());
        driver.setPhoneNumber(dto.getPhoneNumber());
        driver.setPassword(dto.getPassword());
        return driver;
    }

    public DriverDTO DriverToDriverDTO(Driver driver) {
        DriverDTO driverDTO = new DriverDTO();
        driverDTO.setFirstName(driver.getFirstName());
        driverDTO.setLastName(driver.getLastName());
        driverDTO.setUsername(driver.getUsername());
        driverDTO.setPhoneNumber(driver.getPhoneNumber());
        return driverDTO;
    }
}
