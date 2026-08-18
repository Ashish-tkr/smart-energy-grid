package com.smartenergy.gridmonitor;

import org.springframework.batch.item.ItemProcessor;

public class AnomalyProcessor implements ItemProcessor<MeterReading, MeterReading> {
    @Override
    public MeterReading process(MeterReading item) throws Exception {
        // Simulate anomaly detection logic
        if (item.getEnergyConsumptionKwh() > 100) {
            System.out.println("⚠️ Batch anomaly: Meter " + item.getMeterId() + " high consumption " + item.getEnergyConsumptionKwh());
        }
        return item; // pass through (or you could mark it)
    }
}