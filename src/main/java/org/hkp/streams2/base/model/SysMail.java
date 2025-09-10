package org.hkp.streams2.base.model;

import lombok.Data;
import java.util.Date;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Data
public class SysMail extends Entity {
    
    private String emailSubject;
    
    private String emailMode;
    
    private String content;
    
    private String status;
    
    private LocalDateTime sendTime;
    
    private String errorReason;
    
}