package org.hkp.streams2.base.dto.user_group.create;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreateUserGroupResponse {
    
        private Long id;
    
        private String description;
    
        private String type;
    
        private boolean corporateUserInd;
    
        private LocalDateTime createTime;
    
        private String createBy;
    
        private LocalDateTime updateTime;
    
        private String updateBy;
    
        private boolean deleted;
    
        private LocalDateTime deleteTime;
    
        private String deleteBy;
    
        private String status;
    
}