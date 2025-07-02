package org.hkp.streams2.base.dto.role_function.update;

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
public class UpdateRoleFunctionRequest {
    
        private Long id;
    
        private String roleId;
    
        private String functionId;
    
        private boolean canView;
    
        private boolean canCreate;
    
        private boolean canEdit;
    
        private boolean canDelete;
    
        private LocalDateTime updateTime;
    
}