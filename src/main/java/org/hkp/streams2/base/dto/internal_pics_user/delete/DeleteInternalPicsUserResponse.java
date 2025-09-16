package org.hkp.streams2.base.dto.internal_pics_user.delete;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DeleteInternalPicsUserResponse {
    
        private Long id;
    
        private String akPost;

        private String status;

        private Integer securityLevel;

        private String createByType;

        private String updateByType;

        private String deleteByType;
        private LocalDateTime createTime;
    
        private String createBy;
    
        private LocalDateTime updateTime;
    
        private String updateBy;
    
        private boolean deleted;
    
        private LocalDateTime deleteTime;
    
        private String deleteBy;
    
}