package org.hkp.streams2.base.dto.sys_mail_recipient.create;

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
public class CreateSysMailRecipientRequest {
    
    private Long sysMailId;
    
    private String type;
    
    private String emailAddr;
    
}