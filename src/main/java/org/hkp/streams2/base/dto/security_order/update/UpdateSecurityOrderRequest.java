package org.hkp.streams2.base.dto.security_order.update;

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
public class UpdateSecurityOrderRequest {
    
        private Long id;
    
        private String disclaimerDetail;
    
        private String orderSummary;
    
        private String orderDetail;
    
        @Getter(value = AccessLevel.NONE)
        @Setter
        private String createTimeOld;

        public Date getCreateTimeOld(){
            return DateTimeUtil.formatterStringToDateYYYYMMDD(createTimeOld);
        }
    
        private String createByOld;
    
        @Getter(value = AccessLevel.NONE)
        @Setter
        private String updateTimeOld;

        public Date getUpdateTimeOld(){
            return DateTimeUtil.formatterStringToDateYYYYMMDD(updateTimeOld);
        }
    
        private String updateByOld;
    
        private LocalDateTime updateTime;
    
}