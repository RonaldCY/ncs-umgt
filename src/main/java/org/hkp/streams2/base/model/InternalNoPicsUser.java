package org.hkp.streams2.base.model;

import lombok.Data;

@Data
public class InternalNoPicsUser extends Entity {
    
    private String officerUi;
    
    private String officerName;

    private String status;
    
    private String email;
    
    private Integer securityLevel;

    private String post;

    private String createByType;

    private String updateByType;

    private String deleteByType;
}