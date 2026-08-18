package com.smartenergy.gridmonitor;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class AnomalyServiceTest {

    @Autowired
    private AnomalyService anomalyService;

    @Autowired
    private MeterReadingRepository repository;

    @Test
    void testAnomalyDetection() {

        // Create 5 historical readings for meter 1
        for (int i = 0; i < 5; i++) {
            MeterReading reading = new MeterReading();
            reading.setMeterId(1L);
            reading.setEnergyConsumptionKwh(100.0);
            reading.setTimestamp(LocalDateTime.now().minusMinutes(5 - i));

            repository.save(reading);
        }

        // Current reading is 500 kWh.
        // Historical average = 100 kWh.
        // Anomaly threshold = 100 * 2.5 = 250 kWh.
        // Therefore, 500 kWh should be detected as an anomaly.
        String result = anomalyService.detectAnomaly(1L, 500.0);

        assertTrue(result.contains("ANOMALY"));
    }
}
