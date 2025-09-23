package org.hkp.streams2.base.dto.staff_user_role.search;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.AccessLevel;
import java.time.LocalDateTime;
import org.hkp.streams2.base.util.DateTimeUtil;
import org.hkp.streams2.base.criteria.Criteria;

import java.util.List;
import java.util.Map;
import java.util.Date;
import java.math.BigDecimal;

@Data
public class SearchStaffUserRoleRequest extends Criteria {
    
    private Long id;
    
    private Long roleId;
    
    private Long userId;

    private String createByType;

    private String updateByType;

    private String deleteByType;

    private List<Long> roleIdList;
}