package org.hkp.streams2.base.dto.pics_user_role.update;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UpdatePicsUserRoleResponse {
    
        private Long id;

        private Long internalPicsUserId;

        private Long roleId;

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