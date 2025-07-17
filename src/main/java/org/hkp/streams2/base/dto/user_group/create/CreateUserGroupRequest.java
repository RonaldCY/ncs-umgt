package org.hkp.streams2.base.dto.user_group.create;

import lombok.Data;

@Data
public class CreateUserGroupRequest {
    
    private String description;
    
    private String type;
    
    private boolean corporateUserInd;
    
    private String status;
    
}