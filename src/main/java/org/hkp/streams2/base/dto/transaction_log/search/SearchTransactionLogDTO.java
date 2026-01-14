package org.hkp.streams2.base.dto.transaction_log.search;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
@Data
public class SearchTransactionLogDTO {

  
      
        
      
      private Long id;
    
      
        
      
      private String transactionId;
    
      
        
          @JsonFormat(pattern = "yyyy-MM-dd")
        
      
      private LocalDateTime dtTransaction;
    
      
        
      
      private String atFlag;
    
      
        
      
      private String actionBy;
    
      
        
      
      private String functionId;
    
      
        
      
      private String action;
    
      
        
      
      private String recordId;
    
      
        
      
      private String tableHitted;
    
      
        
      
      private String description;
    
      
        
      
      private String caseRef;
    
      
        
          @JsonFormat(pattern = "yyyy-MM-dd")
        
      
      private LocalDateTime createTimeOld;
    
      
        
      
      private String createByOld;
    
      
        
          @JsonFormat(pattern = "yyyy-MM-dd")
        
      
      private LocalDateTime updateTimeOld;
    
      
        
      
      private String updateByOld;
    
      
        
          @JsonFormat(pattern = "yyyy-MM-dd")
        
      
      private LocalDateTime createTime;
    
      
        
      
      private String createBy;
    
      
      private LocalDateTime updateTime;
    
      
        
      
      private String updateBy;
    
      
        
      
      private boolean deleted;
    
      
        
          @JsonFormat(pattern = "yyyy-MM-dd")
        
      
      private LocalDateTime deleteTime;
    
      
        
      
      private String deleteBy;
    
}