package org.hkp.streams2.base.dto.user_group_assignment.search;

import lombok.Data;
import org.hkp.streams2.base.criteria.Criteria;

@Data
public class SearchUserGroupAssignmentRequest extends Criteria {
    
    private Long id;
    
    private Long userGroupId;
    
    private Long userId;
    
    private Integer akPost;
    
    private boolean createByInternal;
    
    private boolean updateByInternal;
    
    private boolean deletedByInternal;
    
}