package org.hkp.streams2.base.model;

import lombok.Data;

@Data
public class UserGroup extends Entity {
    
    private String description;
    
    private String type;
    
    private boolean corporateUserInd;
    
    private String status;
    
}