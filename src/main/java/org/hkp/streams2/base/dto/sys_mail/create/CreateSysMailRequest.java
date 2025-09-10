package org.hkp.streams2.base.dto.sys_mail.create;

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
public class CreateSysMailRequest {
    
    private String emailSubject;
    
    private String emailMode;
    
    private String content;
    
    private String status;
    
    private String sendTime;
    
    private String errorReason;
    
}