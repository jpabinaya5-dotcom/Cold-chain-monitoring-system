package com.coldchain.backend.controller;

import com.coldchain.backend.model.SensorData;
import com.coldchain.backend.repository.SensorDataRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sensors")
@CrossOrigin(origins = "http://localhost:5173")
public class SensorDataController {

    private final SensorDataRepository repository;

    public SensorDataController(SensorDataRepository repository) {
        this.repository = repository;
    }

    // Get all sensor readings
    @GetMapping
    public List<SensorData> getAllSensorData() {
        return repository.findAll();
    }

    // Get latest sensor reading
    @GetMapping("/latest")
    public SensorData getLatestSensorData() {

        List<SensorData> data = repository.findAll();

        if (data.isEmpty()) {
            return null;
        }

        return data.get(data.size() - 1);
    }

    // Get sensor history
    @GetMapping("/history")
    public List<SensorData> getSensorHistory() {
        return repository.findAll();
    }

    // Save sensor reading
    @PostMapping
    public SensorData saveSensorData(@RequestBody SensorData sensorData) {
        return repository.save(sensorData);
    }
}