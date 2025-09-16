package org.hkp.streams2.base.dto.pics_user_role.search;

import lombok.Data;
import org.hkp.streams2.base.criteria.Criteria;

@Data
public class SearchPicsUserRoleRequest extends Criteria {
    
    private Long id;

    private Long internalPicsUserId;

    private Long roleId;

    private String createByType;

    private String updateByType;

    private String deleteByType;
}