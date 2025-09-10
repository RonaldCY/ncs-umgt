package org.hkp.streams2.base.dto.sys_mail_recipient.create;

import lombok.Data;

import java.util.Map;
import java.util.Date;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Data
public class CreateSysMailRecipientResponse {
    
        private Long id;
    
        private Long sysMailId;
    
        private String type;
    
        private String emailAddr;
    
        private LocalDateTime createTime;
    
        private String createBy;
    
        private LocalDateTime updateTime;
    
        private String updateBy;
    
        private boolean deleted;
    
        private LocalDateTime deleteTime;
    
        private String deleteBy;
    
}