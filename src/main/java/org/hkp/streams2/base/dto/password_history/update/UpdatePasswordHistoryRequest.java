package org.hkp.streams2.base.dto.password_history.update;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UpdatePasswordHistoryRequest {
    
        private Long id;
    
        private Integer userPkId;
    
        private String password;
    
        private LocalDateTime updateTime;
    
}