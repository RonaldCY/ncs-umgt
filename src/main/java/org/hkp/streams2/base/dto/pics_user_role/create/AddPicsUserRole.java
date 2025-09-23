package org.hkp.streams2.base.dto.pics_user_role.create;

import lombok.Data;

/**
 * @author P1344351
 * @date 2025/5/7
 */
@Data
public class AddPicsUserRole {

    private Long internalPicsUserId;

    private Long roleId;

    private String createBy;

    private String createByType;

    private String updateByType;

    private String deleteByType;
}
