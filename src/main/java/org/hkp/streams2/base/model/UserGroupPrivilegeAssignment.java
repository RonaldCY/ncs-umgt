package org.hkp.streams2.base.model;

import lombok.Data;

@Data
public class UserGroupPrivilegeAssignment extends Entity {
    
    private String privilegeCode;
    
    private Integer userGroupId;
    
    private boolean canUpdate;
    
    private boolean canView;
    
    private boolean canCreate;
    
    private boolean canDelete;
    
}