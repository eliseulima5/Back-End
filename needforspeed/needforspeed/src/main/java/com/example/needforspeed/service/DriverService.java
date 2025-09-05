package com.example.needforspeed.service;

import com.example.needforspeed.model.Driver;
import com.example.needforspeed.repository.DriverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class DriverService {

    @Autowired
    private DriverRepository driverRepository;

    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }

    public Driver getDriverById(Long id) {
        Optional<Driver> driver = driverRepository.findById(id);
        if (driver.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Piloto não encontrado com ID: " + id);
        }
        return driver.get();
    }

    public Driver createDriver(Driver driver) {
        return driverRepository.save(driver);
    }

    public Driver updateDriver(Long id, Driver driverDetails) {
        Driver driver = getDriverById(id);
        driver.setName(driverDetails.getName());
        driver.setTeam(driverDetails.getTeam());
        driver.setAge(driverDetails.getAge());
        return driverRepository.save(driver);
    }

    public void deleteDriver(Long id) {
        Driver driver = getDriverById(id);
        driverRepository.delete(driver);
    }
}