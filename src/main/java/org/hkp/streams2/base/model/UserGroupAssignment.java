package org.hkp.streams2.base.model;

import lombok.Data;

@Data
public class UserGroupAssignment extends Entity {
    
    private Long userGroupId;
    
    private Long userId;
    
    private Integer akPost;
    
    private boolean createByInternal;
    
    private boolean updateByInternal;
    
    private boolean deletedByInternal;
    
}