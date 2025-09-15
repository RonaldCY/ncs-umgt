package org.hkp.streams2.base.dto.staff_user_role.create;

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
public class CreateStaffUserRoleRequest {
    
    private Long roleId;
    
    private Long userId;

    private String createByType;

    private String updateByType;

    private String deleteByType;
}