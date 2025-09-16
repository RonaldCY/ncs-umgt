package org.hkp.streams2.base.dto.no_pics_user_role.update;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UpdateNoPicsUserRoleResponse {
    
        private Long id;

        private Long roleId;

        private Long internalNoPicsUserId;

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