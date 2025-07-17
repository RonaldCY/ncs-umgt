package org.hkp.streams2.base.dto.user_group_assignment.create;

import lombok.Data;

@Data
public class CreateUserGroupAssignmentRequest {
    
    private Long userGroupId;
    
    private Long userId;
    
    private Integer akPost;
    
    private boolean createByInternal;
    
    private boolean updateByInternal;
    
    private boolean deletedByInternal;
    
}