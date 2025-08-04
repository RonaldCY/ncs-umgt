package org.hkp.streams2.base.dto.pics_user_role.create;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreatePicsUserRoleResponse {
    
        private Long id;
    
        private String location;
    
        private String postType;
    
        private String designation;
    
        private String seqNo;
    
        private String roleId;
    
        private LocalDateTime createTime;
    
        private String createBy;
    
        private LocalDateTime updateTime;
    
        private String updateBy;
    
        private boolean deleted;
    
        private LocalDateTime deleteTime;
    
        private String deleteBy;
    
}