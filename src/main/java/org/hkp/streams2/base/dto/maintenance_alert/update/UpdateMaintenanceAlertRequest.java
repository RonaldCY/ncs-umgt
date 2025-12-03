package org.hkp.streams2.base.dto.maintenance_alert.update;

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
public class UpdateMaintenanceAlertRequest {
    
        private Long maintId;
    
        private String header;
    
        private String content;
    
        @Getter(value = AccessLevel.NONE)
        @Setter
        private String startTime;

        public Date getStartTime(){
            return DateTimeUtil.formatterStringToDateYYYYMMDD(startTime);
        }
    
        @Getter(value = AccessLevel.NONE)
        @Setter
        private String endTime;

        public Date getEndTime(){
            return DateTimeUtil.formatterStringToDateYYYYMMDD(endTime);
        }
    
        private LocalDateTime updateTime;
    
}