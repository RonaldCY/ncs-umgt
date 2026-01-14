package org.hkp.streams2.base.dto.transaction_img_data.delete;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DeleteTransactionImgDataResponse {
    
        private Long id;
    
        private String dataId;
    
        private String transactionId;
    
        private Integer headerId;
    
        private String dataBefore;
    
        private String dataAfter;
    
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