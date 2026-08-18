package com.smartenergy.gridmonitor;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class MeterReading {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long meterId;
    private Double energyConsumptionKwh;
    private LocalDateTime timestamp;

    public MeterReading() {}
    public MeterReading(Long meterId, Double energyConsumptionKwh, LocalDateTime timestamp) {
        this.meterId = meterId;
        this.energyConsumptionKwh = energyConsumptionKwh;
        this.timestamp = timestamp;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getMeterId() { return meterId; }
    public void setMeterId(Long meterId) { this.meterId = meterId; }
    public Double getEnergyConsumptionKwh() { return energyConsumptionKwh; }
    public void setEnergyConsumptionKwh(Double energyConsumptionKwh) { this.energyConsumptionKwh = energyConsumptionKwh; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}