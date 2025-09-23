package org.hkp.streams2.base.dto.internal_pics_user.search;

import lombok.Data;
import org.hkp.streams2.base.criteria.Criteria;

@Data
public class SearchInternalPicsUserRequest extends Criteria {
    
    private Long id;
    
    private String akPost;

    private String status;
    
    private Integer securityLevel;

    private String createByType;

    private String updateByType;

    private String deleteByType;
}