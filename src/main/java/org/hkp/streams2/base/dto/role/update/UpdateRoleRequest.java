package org.hkp.streams2.base.dto.role.update;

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
public class UpdateRoleRequest {
    
        private Long id;
    
        private String roleId;
    
        private String roleName;
    
        private String roleDesc;
    
        private String status;
    
        private LocalDateTime updateTime;
    
}