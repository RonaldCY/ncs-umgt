package org.hkp.streams2.base.dto.internal_pics_user.update;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UpdateInternalPicsUserRequest {
    
        private Long id;
    
        private String akPost;
    
        private String status;

        private Integer securityLevel;
    
        private LocalDateTime updateTime;

        private String createByType;

        private String updateByType;

        private String deleteByType;
}