package org.hkp.streams2.base.dto.password_history.create;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreatePasswordHistoryResponse {
    
        private Long id;
    
        private Integer userPkId;
    
        private String password;
    
        private LocalDateTime createTime;
    
        private String createBy;
    
        private LocalDateTime updateTime;
    
        private String updateBy;
    
        private boolean deleted;
    
        private LocalDateTime deleteTime;
    
        private String deleteBy;
    
}