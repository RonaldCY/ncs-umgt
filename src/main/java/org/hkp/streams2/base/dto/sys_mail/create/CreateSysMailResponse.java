package org.hkp.streams2.base.dto.sys_mail.create;

import lombok.Data;

import java.util.Map;
import java.util.Date;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Data
public class CreateSysMailResponse {
    
        private Long id;
    
        private String emailSubject;
    
        private String emailMode;
    
        private String content;
    
        private String status;
    
        private LocalDateTime sendTime;
    
        private String errorReason;
    
        private LocalDateTime createTime;
    
        private String createBy;
    
        private LocalDateTime updateTime;
    
        private String updateBy;
    
        private boolean deleted;
    
        private LocalDateTime deleteTime;
    
        private String deleteBy;
    
}