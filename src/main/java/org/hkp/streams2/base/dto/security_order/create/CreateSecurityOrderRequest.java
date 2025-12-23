package org.hkp.streams2.base.dto.security_order.create;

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
public class CreateSecurityOrderRequest {
    
    private String disclaimerDetail;
    
    private String orderSummary;
    
    private String orderDetail;
    
    private String createTimeOld;
    
    private String createByOld;
    
    private String updateTimeOld;
    
    private String updateByOld;
    
}