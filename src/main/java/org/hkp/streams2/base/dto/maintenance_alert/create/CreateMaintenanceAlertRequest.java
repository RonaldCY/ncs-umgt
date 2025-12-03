package org.hkp.streams2.base.dto.maintenance_alert.create;

import lombok.Data;
import java.util.Map;
import java.util.Date;
import lombok.Getter;
import lombok.Setter;
import lombok.AccessLevel;
import java.time.LocalDateTime;
import org.hkp.streams2.base.util.DateTimeUtil;
import java.math.BigDecimal;

@Data
public class CreateMaintenanceAlertRequest {
    
    private Long maintId;
    
    private String header;
    
    private String content;
    
    private String startTime;
    
    private String endTime;
    
}