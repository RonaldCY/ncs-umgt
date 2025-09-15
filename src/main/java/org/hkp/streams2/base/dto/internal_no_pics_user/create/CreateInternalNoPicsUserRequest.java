package org.hkp.streams2.base.dto.internal_no_pics_user.create;

import lombok.Data;

@Data
public class CreateInternalNoPicsUserRequest {
    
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