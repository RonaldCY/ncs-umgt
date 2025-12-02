package org.hkp.streams2.base.dto.internal_pics_user.search;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InternalNoPicsUserDetailResponse {
    private Long id;

    private String akPost;

    private String status;

    private Integer securityLevel;

    private String location;

    private String postType;

    private String designation;

    private String seqNo;

    private String chineseName;

    private String familyName;

    private String middleName;

    private String givenName;

    private String rank;

    private LocalDateTime updateTime;

    private List<Long> roleResultList;
}
