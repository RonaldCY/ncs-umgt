package org.hkp.streams2.base.dto.pics_user_role.search;

import lombok.Data;
import org.hkp.streams2.base.criteria.Criteria;

@Data
public class SearchPicsUserRoleRequest extends Criteria {
    
    private Long id;
    
    private String location;
    
    private String postType;
    
    private String designation;
    
    private String seqNo;
    
    private String roleId;
    
}