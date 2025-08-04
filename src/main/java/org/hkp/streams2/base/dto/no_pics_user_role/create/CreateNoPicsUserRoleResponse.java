package org.hkp.streams2.base.dto.no_pics_user_role.create;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreateNoPicsUserRoleResponse {
    
        private Long id;
    
        private String roleId;
    
        private Long seqNo;
    
        private LocalDateTime createTime;
    
        private String createBy;
    
        private LocalDateTime updateTime;
    
        private String updateBy;
    
        private boolean deleted;
    
        private LocalDateTime deleteTime;
    
        private String deleteBy;
    
}