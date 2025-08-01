package org.hkp.streams2.base.dto.no_pics_user_role.update;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UpdateNoPicsUserRoleRequest {
    
        private Long id;
    
        private String roleId;
    
        private Long seqNo;
    
        private LocalDateTime updateTime;
    
}