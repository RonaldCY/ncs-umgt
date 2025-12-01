package org.hkp.streams2.base.dto.security_order.search;

import lombok.Data;
import java.util.Date;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import com.fasterxml.jackson.annotation.JsonFormat;
@Data
public class SearchSecurityOrderDTO {

  
      
        
      
      private Long id;
    
      
        
      
      private String disclaimerDetail;
    
      
        
      
      private String orderSummary;
    
      
        
      
      private String orderDetail;
    
      
        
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