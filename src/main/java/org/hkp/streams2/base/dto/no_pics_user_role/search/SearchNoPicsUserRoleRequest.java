package org.hkp.streams2.base.dto.no_pics_user_role.search;

import lombok.Data;
import org.hkp.streams2.base.criteria.Criteria;

@Data
public class SearchNoPicsUserRoleRequest extends Criteria {
    
    private Long id;

    private Long roleId;

    private Long internalNoPicsUserId;

    private String createByType;

    private String updateByType;

    private String deleteByType;
}