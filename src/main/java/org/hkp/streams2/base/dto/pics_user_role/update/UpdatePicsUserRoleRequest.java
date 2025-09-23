package org.hkp.streams2.base.dto.pics_user_role.update;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UpdatePicsUserRoleRequest {
    
        private Long id;

        private Long internalPicsUserId;

        private Long roleId;

        private String createByType;

        private String updateByType;

        private String deleteByType;
        private LocalDateTime updateTime;
    
}