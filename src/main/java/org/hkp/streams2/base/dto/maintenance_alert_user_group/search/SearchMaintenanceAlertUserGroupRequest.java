package org.hkp.streams2.base.dto.maintenance_alert_user_group.search;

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
public class SearchMaintenanceAlertUserGroupRequest extends Criteria {
    
    private Long id;
    
    private Long maintId;
    
    private String userType;
    
}