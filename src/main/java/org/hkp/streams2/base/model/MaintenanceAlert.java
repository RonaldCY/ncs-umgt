package org.hkp.streams2.base.model;

import lombok.Data;
import java.util.Date;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Data
public class MaintenanceAlert extends Entity {
    
    private Long maintId;
    
    private String header;
    
    private String content;
    
    private LocalDateTime startTime;
    
    private LocalDateTime endTime;
    
}