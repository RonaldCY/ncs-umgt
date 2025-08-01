package org.hkp.streams2.base.dto.user_status.delete;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DeleteUserStatusResponse {
    
        private Long id;
    
        private Long akPost;
    
        private String status;
    
        private LocalDateTime createTime;
    
        private String createBy;
    
        private LocalDateTime updateTime;
    
        private String updateBy;
    
        private boolean deleted;
    
        private LocalDateTime deleteTime;
    
        private String deleteBy;
    
}