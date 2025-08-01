package org.hkp.streams2.base.dto.user_role.search;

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
public class SearchUserRoleRequest extends Criteria {
    
    private Long id;
    
    private Long roleId;
    
    private Long userId;
    
}