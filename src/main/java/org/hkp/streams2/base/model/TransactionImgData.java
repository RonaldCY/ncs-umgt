package org.hkp.streams2.base.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TransactionImgData extends Entity {
    
    private String dataId;
    
    private String transactionId;
    
    private Integer headerId;
    
    private String dataBefore;
    
    private String dataAfter;
    
    private LocalDateTime createTimeOld;
    
    private String createByOld;
    
    private LocalDateTime updateTimeOld;
    
    private String updateByOld;
    
}