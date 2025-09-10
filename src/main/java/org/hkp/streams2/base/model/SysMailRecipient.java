package org.hkp.streams2.base.model;

import lombok.Data;
import java.util.Date;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Data
public class SysMailRecipient extends Entity {
    
    private Long sysMailId;
    
    private String type;
    
    private String emailAddr;
    
}