package org.hkp.streams2.base.dto.maintenance_alert_user_group.search;

import lombok.Data;
import java.util.Date;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import com.fasterxml.jackson.annotation.JsonFormat;
@Data
public class SearchMaintenanceAlertUserGroupDTO {

  
      
        
      
      private Long id;
    
      
        
      
      private Long maintId;
    
      
        
      
      private String userType;
    
      
        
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