package org.hkp.streams2.base.dto.role.create;

import lombok.Data;

import java.util.Map;
import java.util.Date;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Data
public class CreateRoleResponse {
    
        private Long id;
    
        private String roleId;
    
        private String roleName;
    
        private String roleDesc;
    
        private String status;
    
        private LocalDateTime createTime;
    
        private String createBy;
    
        private LocalDateTime updateTime;
    
        private String updateBy;
    
        private boolean deleted;
    
        private LocalDateTime deleteTime;
    
        private String deleteBy;
    
}