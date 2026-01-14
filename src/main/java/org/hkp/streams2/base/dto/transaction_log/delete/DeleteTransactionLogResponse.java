package org.hkp.streams2.base.dto.transaction_log.delete;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DeleteTransactionLogResponse {
    
        private Long id;
    
        private String transactionId;
    
        private LocalDateTime dtTransaction;
    
        private String atFlag;
    
        private String actionBy;
    
        private String functionId;
    
        private String action;
    
        private String recordId;
    
        private String tableHitted;
    
        private String description;
    
        private String caseRef;
    
        private LocalDateTime createTimeOld;
    
        private String createByOld;
    
        private LocalDateTime updateTimeOld;
    
        private String updateByOld;
    
        private LocalDateTime createTime;
    
        private String createBy;
    
        private LocalDateTime updateTime;
    
        private String updateBy;
    
        private boolean deleted;
    
        private LocalDateTime deleteTime;
    
        private String deleteBy;
    
}