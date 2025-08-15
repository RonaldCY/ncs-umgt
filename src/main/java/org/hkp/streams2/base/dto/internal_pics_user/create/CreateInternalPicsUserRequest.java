package org.hkp.streams2.base.dto.internal_pics_user.create;

import lombok.Data;

@Data
public class CreateInternalPicsUserRequest {
    
    private String akPost;

    private String status;
    
    private Integer securityLevel;
    
}