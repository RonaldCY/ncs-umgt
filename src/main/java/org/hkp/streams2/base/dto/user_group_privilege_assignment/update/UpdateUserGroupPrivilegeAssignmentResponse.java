package org.hkp.streams2.base.dto.user_group_privilege_assignment.update;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UpdateUserGroupPrivilegeAssignmentResponse {
    
        private Long id;
    
        private String privilegeCode;
    
        private Integer userGroupId;
    
        private boolean canUpdate;
    
        private boolean canView;
    
        private boolean canCreate;
    
        private boolean canDelete;
    
        private LocalDateTime createTime;
    
        private String createBy;
    
        private LocalDateTime updateTime;
    
        private String updateBy;
    
        private boolean deleted;
    
        private LocalDateTime deleteTime;
    
        private String deleteBy;
    
}