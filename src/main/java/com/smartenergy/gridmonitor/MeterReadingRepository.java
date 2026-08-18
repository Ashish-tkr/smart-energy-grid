package com.smartenergy.gridmonitor;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MeterReadingRepository extends JpaRepository<MeterReading, Long> {
    List<MeterReading> findByMeterId(Long meterId);
}