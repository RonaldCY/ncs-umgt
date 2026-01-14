package org.hkp.streams2.base.dto.internal_pics_user.search;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hkp.streams2.base.criteria.Criteria;

/**
 * @author P1344351
 * @date 2025/4/30
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SrchAllUserResult extends Criteria {

    private Long id;

    private String akPost;

    private String status;

    private String securityLevel;

    private String location;

    private String postType;

    private String designation;

    private String seqNo;

    private String chineseName;

    private String familyName;

    private String middleName;

    private String givenName;

    private String rank;
}
