package org.hkp.streams2.base.dto.role.search;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchRole {

    private String roleName;

    private String status;

    private String roleType;

    private String roleDesc;

    private String orderBy;

    private String order;

    private Integer offset = 0;

    private Integer limit = 100;
}
