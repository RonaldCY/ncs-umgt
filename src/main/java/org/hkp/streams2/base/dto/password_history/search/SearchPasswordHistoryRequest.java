package org.hkp.streams2.base.dto.password_history.search;

import lombok.Data;
import org.hkp.streams2.base.criteria.Criteria;

@Data
public class SearchPasswordHistoryRequest extends Criteria {
    
    private Long id;
    
    private Integer userPkId;
    
    private String password;
    
}