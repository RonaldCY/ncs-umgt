package org.hkp.streams2.base.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TransactionLog extends Entity {
    
    private String transactionId;
    
    private LocalDateTime dtTransaction;
    
    private String atFlag;

    private String actionByType;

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
    
}