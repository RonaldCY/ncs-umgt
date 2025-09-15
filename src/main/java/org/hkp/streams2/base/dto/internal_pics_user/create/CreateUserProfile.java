package org.hkp.streams2.base.dto.internal_pics_user.create;

import lombok.Data;

/**
 * @author P1344351
 * @date 2025/5/6
 */
@Data
public class CreateUserProfile {

    private Long internalPicsUserId;

    private String akPost;

    private String status;

    private Integer securityLevel;

    private String createBy;

    private String createByType;

    private String updateByType;

    private String deleteByType;
}
