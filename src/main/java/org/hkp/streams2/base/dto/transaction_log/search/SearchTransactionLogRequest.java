package org.hkp.streams2.base.dto.transaction_log.search;

import lombok.Data;
import org.hkp.streams2.base.criteria.Criteria;

@Data
public class SearchTransactionLogRequest extends Criteria {
    
    private Long id;
    
    private String transactionId;
    
    private String dtTransaction;
    
    private String atFlag;
    
    private String actionBy;
    
    private String functionId;
    
    private String action;
    
    private String recordId;
    
    private String tableHitted;
    
    private String description;
    
    private String caseRef;
    
    private String createTimeOld;
    
    private String createByOld;
    
    private String updateTimeOld;
    
    private String updateByOld;
    
}