package org.hkp.streams2.base.dto.user_group_privilege_assignment.update;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UpdateUserGroupPrivilegeAssignmentRequest {
    
        private Long id;
    
        private String privilegeCode;
    
        private Integer userGroupId;
    
        private boolean canUpdate;
    
        private boolean canView;
    
        private boolean canCreate;
    
        private boolean canDelete;
    
        private LocalDateTime updateTime;
    
}