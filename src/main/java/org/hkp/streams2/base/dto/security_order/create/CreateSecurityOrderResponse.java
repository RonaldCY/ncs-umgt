package org.hkp.streams2.base.dto.security_order.create;

import lombok.Data;

import java.util.Map;
import java.util.Date;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Data
public class CreateSecurityOrderResponse {
    
        private Long id;
    
        private String disclaimerDetail;
    
        private String orderSummary;
    
        private String orderDetail;
    
        private LocalDateTime createTimeOld;
    
        private String createByOld;
    
        private LocalDateTime updateTimeOld;
    
        private String updateByOld;
    
        private LocalDateTime createTime;
    
        private String createBy;
    
        private LocalDateTime updateTime;
    
        private String updateBy;
    
        private boolean deleted;
    
        private LocalDateTime deleteTime;
    
        private String deleteBy;
    
}