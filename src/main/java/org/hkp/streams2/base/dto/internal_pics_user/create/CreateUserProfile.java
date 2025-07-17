package org.hkp.streams2.base.dto.internal_pics_user.create;

import lombok.Data;

/**
 * @author P1344351
 * @date 2025/5/6
 */
@Data
public class CreateUserProfile {

    private String officerUi;

    private String officerName;

    private String familyName;

    private String givenName;

    private String middleName;

    private String location;

    private String postType;

    private String designation;

    private Integer seqNo;

    private String rank;

    private String userType;

    private String status;

    private Integer securityLevel;

    private String createBy;
}
