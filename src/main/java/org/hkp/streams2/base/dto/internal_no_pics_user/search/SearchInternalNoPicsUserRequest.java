package org.hkp.streams2.base.dto.internal_no_pics_user.search;

import lombok.Data;
import org.hkp.streams2.base.criteria.Criteria;

@Data
public class SearchInternalNoPicsUserRequest extends Criteria {
    
    private Long id;
    
    private String officerUi;
    
    private String officerName;
    
    private String location;
    
    private String postType;
    
    private String designation;
    
    private String seqNo;
    
    private String rank;
    
    private String userType;
    
    private String familyName;
    
    private String givenName;
    
    private String middleName;
    
    private String status;
    
    private String email;
    
    private Integer securityLevel;
    
}