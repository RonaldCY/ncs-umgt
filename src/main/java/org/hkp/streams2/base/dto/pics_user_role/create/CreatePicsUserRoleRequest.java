package org.hkp.streams2.base.dto.pics_user_role.create;

import lombok.Data;

@Data
public class CreatePicsUserRoleRequest {

    private Long internalPicsUserId;

    private Long roleId;

    private String createByType;

    private String updateByType;

    private String deleteByType;
}