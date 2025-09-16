package org.hkp.streams2.base.dto.no_pics_user_role.create;

import lombok.Data;

@Data
public class CreateNoPicsUserRoleRequest {
    
    private Long roleId;
    
    private Long internalNoPicsUserId;

    private String createByType;

    private String updateByType;

    private String deleteByType;
}