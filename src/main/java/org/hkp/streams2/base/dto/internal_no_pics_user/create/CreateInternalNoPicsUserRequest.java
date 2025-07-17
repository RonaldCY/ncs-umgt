package org.hkp.streams2.base.dto.internal_no_pics_user.create;

import lombok.Data;

@Data
public class CreateInternalNoPicsUserRequest {
    
    private String officerUi;
    
    private String officerName;
    
    private String location;
    
    private String postType;
    
    private String designation;
    
    private String seqNo;
    
    private String rank;
    
    private String userType;
    
    private String familyName;
    
    private String givenName;
    
    private String middleName;
    
    private String status;
    
    private String email;
    
    private Integer securityLevel;
    
}