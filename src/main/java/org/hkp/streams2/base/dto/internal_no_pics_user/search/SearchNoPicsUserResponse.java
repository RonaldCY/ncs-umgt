package org.hkp.streams2.base.dto.internal_no_pics_user.search;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchNoPicsUserResponse {
    private Long id;

    private String officerUi;

    private String officerName;

    private String status;

    private String email;

    private Integer securityLevel;

    private String post;

    private String createByType;

    private String updateByType;

    private String deleteByType;
}
