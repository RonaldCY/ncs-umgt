package org.hkp.streams2.base.dto.password_history.create;

import lombok.Data;

@Data
public class CreatePasswordHistoryRequest {
    
    private Integer userPkId;
    
    private String password;
    
}