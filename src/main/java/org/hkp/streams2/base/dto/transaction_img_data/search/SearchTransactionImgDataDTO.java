package org.hkp.streams2.base.dto.transaction_img_data.search;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
@Data
public class SearchTransactionImgDataDTO {

  
      
        
      
      private Long id;
    
      
        
      
      private String dataId;
    
      
        
      
      private String transactionId;
    
      
        
      
      private Integer headerId;
    
      
        
      
      private String dataBefore;
    
      
        
      
      private String dataAfter;
    
      
        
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