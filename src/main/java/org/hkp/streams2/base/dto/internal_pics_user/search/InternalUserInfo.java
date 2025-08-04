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

    private Integer securityLevel;

    private LocalDateTime updateTime;

    private String updateBy;
}
