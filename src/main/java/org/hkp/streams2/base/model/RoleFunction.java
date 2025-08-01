package org.hkp.streams2.base.model;

import lombok.Data;
import java.util.Date;
import java.time.LocalDateTime;
import java.math.BigDecimal;

import static org.hkp.streams2.base.util.DateTimeUtil.formatterStringLocalDatetime;

@Data
public class RoleFunction extends Entity {
    
    private Long roleId;
    
    private String functionId;
    
    private boolean canView;
    
    private boolean canCreate;
    
    private boolean canEdit;
    
    private boolean canDelete;
}