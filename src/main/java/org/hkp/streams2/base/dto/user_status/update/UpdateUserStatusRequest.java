package org.hkp.streams2.base.dto.user_status.update;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UpdateUserStatusRequest {
    
        private Long id;
    
        private Long akPost;
    
        private String status;
    
        private LocalDateTime updateTime;
    
}