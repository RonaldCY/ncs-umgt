package org.hkp.streams2.base.dto.maintenance_alert.create;

import lombok.Data;

import java.util.Map;
import java.util.Date;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Data
public class CreateMaintenanceAlertResponse {
    
        private Long maintId;
    
        private String header;
    
        private String content;
    
        private LocalDateTime startTime;
    
        private LocalDateTime endTime;
    
        private LocalDateTime createTime;
    
        private String createBy;
    
        private LocalDateTime updateTime;
    
        private String updateBy;
    
        private boolean deleted;
    
        private LocalDateTime deleteTime;
    
        private String deleteBy;
    
}