package org.hkp.streams2.base.dto.internal_pics_user.search;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author P1344351
 * @date 2025/4/30
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SrchAllUserResult {
    private Long id;
    private String officerUi;
    private String officerName;
    private String familyName;
    private String givenName;
    // private String middleName;
    private String postType;
    // private String seqNo;
    private String designation;
    private String location;
    private String rank;
    private String userType;
    private String securityLevel;
    private String status;
}
