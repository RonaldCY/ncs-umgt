package org.hkp.streams2.base.dto.user_status.search;

import lombok.Data;
import org.hkp.streams2.base.criteria.Criteria;

@Data
public class SearchUserStatusRequest extends Criteria {
    
    private Long id;
    
    private Long akPost;
    
    private String status;
    
}