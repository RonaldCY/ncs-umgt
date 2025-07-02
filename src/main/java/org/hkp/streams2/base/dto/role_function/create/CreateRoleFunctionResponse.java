package org.hkp.streams2.base.dto.role_function.create;

import lombok.Data;

import java.util.Map;
import java.util.Date;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Data
public class CreateRoleFunctionResponse {
    
        private Long id;
    
        private String roleId;
    
        private String functionId;
    
        private boolean canView;
    
        private boolean canCreate;
    
        private boolean canEdit;
    
        private boolean canDelete;
    
        private LocalDateTime createTime;
    
        private String createBy;
    
        private LocalDateTime updateTime;
    
        private String updateBy;
    
        private boolean deleted;
    
        private LocalDateTime deleteTime;
    
        private String deleteBy;
    
}