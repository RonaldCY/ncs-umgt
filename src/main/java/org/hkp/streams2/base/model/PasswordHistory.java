package org.hkp.streams2.base.model;

import lombok.Data;

@Data
public class PasswordHistory extends Entity {
    
    private Long userPkId;
    
    private String password;
    
}