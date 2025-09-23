package org.hkp.streams2.base.dto.staff_user_role.create;

import lombok.Data;

import java.util.Map;
import java.util.Date;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Data
public class CreateStaffUserRoleResponse {
    
        private Long id;
    
        private Long roleId;
    
        private Long userId;

        private String createByType;

        private String updateByType;

        private String deleteByType;

        private LocalDateTime createTime;
    
        private String createBy;
    
        private LocalDateTime updateTime;
    
        private String updateBy;
    
        private boolean deleted;
    
        private LocalDateTime deleteTime;
    
        private String deleteBy;
    
}