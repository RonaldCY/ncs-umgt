package org.hkp.streams2.base.model;

import lombok.Data;
import java.util.Date;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Data
public class Role extends Entity {
    
    private String roleId;
    
    private String roleName;
    
    private String roleDesc;
    
    private String status;
    
}