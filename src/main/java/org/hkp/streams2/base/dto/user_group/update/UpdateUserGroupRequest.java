package org.hkp.streams2.base.dto.user_group.update;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UpdateUserGroupRequest {
    
        private Long id;
    
        private String description;
    
        private String type;
    
        private boolean corporateUserInd;
    
        private String status;
    
        private LocalDateTime updateTime;
    
}