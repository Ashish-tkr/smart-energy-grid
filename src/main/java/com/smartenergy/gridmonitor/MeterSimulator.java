package com.smartenergy.gridmonitor;

import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.Random;

@Component
@EnableScheduling
public class MeterSimulator {

    private final MeterReadingRepository repository;
    private final Random random = new Random();

    public MeterSimulator(MeterReadingRepository repository) {
        this.repository = repository;
    }

    @Scheduled(fixedDelay = 3000)
    public void simulate() {
        Long meterId = (long) (random.nextInt(10) + 1);
        Double consumption = 10 + random.nextDouble() * 40;
        MeterReading reading = new MeterReading(meterId, consumption, LocalDateTime.now());
        repository.save(reading);
        System.out.println("Saved: Meter " + meterId + " -> " + consumption + " kWh");
    }
}