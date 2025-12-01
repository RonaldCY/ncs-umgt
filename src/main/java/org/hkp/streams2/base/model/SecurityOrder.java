package org.hkp.streams2.base.model;

import lombok.Data;
import java.util.Date;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Data
public class SecurityOrder extends Entity {
    
    private String disclaimerDetail;
    
    private String orderSummary;
    
    private String orderDetail;
    
    private LocalDateTime createTimeOld;
    
    private String createByOld;
    
    private LocalDateTime updateTimeOld;
    
    private String updateByOld;
    
}