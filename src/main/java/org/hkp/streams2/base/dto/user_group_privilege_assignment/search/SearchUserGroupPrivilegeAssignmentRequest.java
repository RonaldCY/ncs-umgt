package org.hkp.streams2.base.dto.user_group_privilege_assignment.search;

import lombok.Data;
import org.hkp.streams2.base.criteria.Criteria;

@Data
public class SearchUserGroupPrivilegeAssignmentRequest extends Criteria {
    
    private Long id;
    
    private String privilegeCode;
    
    private Integer userGroupId;
    
    private boolean canUpdate;
    
    private boolean canView;
    
    private boolean canCreate;
    
    private boolean canDelete;
    
}