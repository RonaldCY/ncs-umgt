package org.hkp.streams2.base.dto.sys_mail.update;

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
public class UpdateSysMailRequest {
    
        private Long id;
    
        private String emailSubject;
    
        private String emailMode;
    
        private String content;
    
        private String status;
    
        @Getter(value = AccessLevel.NONE)
        @Setter
        private String sendTime;

        public Date getSendTime(){
            return DateTimeUtil.formatterStringToDateYYYYMMDD(sendTime);
        }
    
        private String errorReason;
    
        private LocalDateTime updateTime;
    
}