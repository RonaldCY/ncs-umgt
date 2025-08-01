package org.hkp.streams2.base.dto.user_group_privilege_assignment.create;

import lombok.Data;

@Data
public class CreateUserGroupPrivilegeAssignmentRequest {
    
    private String privilegeCode;
    
    private Integer userGroupId;
    
    private boolean canUpdate;
    
    private boolean canView;
    
    private boolean canCreate;
    
    private boolean canDelete;
    
}