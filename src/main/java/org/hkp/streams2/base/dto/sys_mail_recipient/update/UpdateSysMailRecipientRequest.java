package org.hkp.streams2.base.dto.sys_mail_recipient.update;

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
public class UpdateSysMailRecipientRequest {
    
        private Long id;
    
        private Long sysMailId;
    
        private String type;
    
        private String emailAddr;
    
        private LocalDateTime updateTime;
    
}