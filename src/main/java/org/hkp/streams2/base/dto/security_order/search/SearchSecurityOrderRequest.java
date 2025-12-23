package org.hkp.streams2.base.dto.security_order.search;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.AccessLevel;
import java.time.LocalDateTime;
import org.hkp.streams2.base.util.DateTimeUtil;
import org.hkp.streams2.base.criteria.Criteria;

import java.util.Map;
import java.util.Date;
import java.math.BigDecimal;

@Data
public class SearchSecurityOrderRequest extends Criteria {
    
    private Long id;
    
    private String disclaimerDetail;
    
    private String orderSummary;
    
    private String orderDetail;
    
    private String createTimeOld;
    
    private String createByOld;
    
    private String updateTimeOld;
    
    private String updateByOld;
    
}