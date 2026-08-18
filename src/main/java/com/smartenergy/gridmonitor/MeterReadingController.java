package com.smartenergy.gridmonitor;

import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/readings")
public class MeterReadingController {

    private final MeterReadingRepository repository;
    private final AnomalyService anomalyService;

    public MeterReadingController(MeterReadingRepository repository, AnomalyService anomalyService) {
        this.repository = repository;
        this.anomalyService = anomalyService;
    }

    @PostMapping
    public String addReading(@RequestBody MeterReading reading) {
        reading.setTimestamp(LocalDateTime.now());
        repository.save(reading);
        return anomalyService.detectAnomaly(reading.getMeterId(), reading.getEnergyConsumptionKwh());
    }

    @GetMapping
    public List<MeterReading> getAll() {
        return repository.findAll();
    }
}