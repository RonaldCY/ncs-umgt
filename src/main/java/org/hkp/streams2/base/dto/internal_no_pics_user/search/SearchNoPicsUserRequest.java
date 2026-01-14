package org.hkp.streams2.base.dto.internal_no_pics_user.search;

import lombok.Data;
import org.hkp.streams2.base.criteria.Criteria;

@Data
public class SearchNoPicsUserRequest extends Criteria {

    private String officerUi;

    private String officerName;

    private String status;

    private String email;

    private String securityLevel;

    private String post;

    private Integer limit;

    private Integer offset;

    private String orderBy;

    private String order;
}
