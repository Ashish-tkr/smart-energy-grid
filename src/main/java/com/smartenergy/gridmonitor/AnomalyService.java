package com.smartenergy.gridmonitor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class AnomalyService {

    private final MeterReadingRepository repository;

    public AnomalyService(MeterReadingRepository repository) {
        this.repository = repository;
    }

    @Transactional(rollbackFor = Exception.class)
    public String detectAnomaly(Long meterId, Double currentReading) {
        List<MeterReading> lastReadings = repository.findByMeterId(meterId);
        if (lastReadings.size() < 5) return "Insufficient data";

        double avg = lastReadings.stream()
                .limit(5)
                .mapToDouble(MeterReading::getEnergyConsumptionKwh)
                .average()
                .orElse(1.0);

        if (currentReading > avg * 2.5) {
            return "ANOMALY: Spike detected for meter " + meterId;
        }
        return "Normal";
    }
}