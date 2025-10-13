package org.hkp.streams2.base.dto.role.create;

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
public class CreateRoleRequest {
    
    private String roleName;
    
    private String roleDesc;
    
    private String status;

    private String roleType;

    private String staffInd;
}