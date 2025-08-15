package org.hkp.streams2.base.dto.internal_no_pics_user.search;

import lombok.Data;

@Data
public class SearchNoPicsUserRequest {

    private String officerUi;

    private String officerName;

    private String rank;

    private String status;

    private String email;

    private Integer securityLevel;

    private String post;

    private Integer limit;

    private Integer offset;

    private String orderBy;

    private String order;
}
