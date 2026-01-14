package org.hkp.streams2.base.dto.role.search;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hkp.streams2.base.criteria.Criteria;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchRole extends Criteria {

    private String roleName;

    private String status;

    private String roleType;

    private String staffInd;

    private String roleDesc;

    private List<Long> roleIdList;

    private String orderBy;

    private String order;

    private Integer offset = 0;

    private Integer limit = 100;
}
