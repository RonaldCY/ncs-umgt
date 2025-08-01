package org.hkp.streams2.base.dto.pics_user_role.update;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UpdatePicsUserRoleRequest {
    
        private Long id;
    
        private String location;
    
        private String postType;
    
        private String designation;
    
        private String seqNo;
    
        private String roleId;
    
        private LocalDateTime updateTime;
    
}