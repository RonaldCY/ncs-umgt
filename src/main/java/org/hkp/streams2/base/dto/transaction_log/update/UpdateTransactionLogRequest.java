package org.hkp.streams2.base.dto.transaction_log.update;

import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.hkp.streams2.base.util.DateTimeUtil;

import java.time.LocalDateTime;
import java.util.Date;

@Data
public class UpdateTransactionLogRequest {
    
        private Long id;
    
        private String transactionId;
    
        @Getter(value = AccessLevel.NONE)
        @Setter
        private String dtTransaction;

        public Date getDtTransaction(){
            return DateTimeUtil.formatterStringToDateYYYYMMDD(dtTransaction);
        }
    
        private String atFlag;
    
        private String actionBy;
    
        private String functionId;
    
        private String action;
    
        private String recordId;
    
        private String tableHitted;
    
        private String description;
    
        private String caseRef;
    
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