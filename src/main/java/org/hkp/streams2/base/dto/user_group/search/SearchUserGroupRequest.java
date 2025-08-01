package org.hkp.streams2.base.dto.user_group.search;

import lombok.Data;
import org.hkp.streams2.base.criteria.Criteria;

@Data
public class SearchUserGroupRequest extends Criteria {
    
    private Long id;
    
    private String description;
    
    private String type;
    
    private boolean corporateUserInd;
    
    private String status;
    
}