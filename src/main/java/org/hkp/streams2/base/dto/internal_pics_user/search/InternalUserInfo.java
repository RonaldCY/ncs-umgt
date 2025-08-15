package org.hkp.streams2.base.dto.internal_pics_user.search;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author P1344351
 * @date 2025/5/8
 */
@Data
public class InternalUserInfo {
    private Long id;

    private String akPost;

    private String status;

    private Integer securityLevel;

    private LocalDateTime updateTime;

    private String updateBy;
}
