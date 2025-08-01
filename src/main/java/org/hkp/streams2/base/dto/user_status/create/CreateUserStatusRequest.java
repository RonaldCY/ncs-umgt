package org.hkp.streams2.base.dto.user_status.create;

import lombok.Data;

@Data
public class CreateUserStatusRequest {
    
    private Long akPost;
    
    private String status;
    
}