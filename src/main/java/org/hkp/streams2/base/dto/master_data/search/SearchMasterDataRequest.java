package org.hkp.streams2.base.dto.master_data.search;

import lombok.Data;
import org.hkp.streams2.base.criteria.Criteria;

@Data
public class SearchMasterDataRequest extends Criteria {
    
    private Long id;
    
    private String code;
    
    private String description;
    
    private String type;
    
    private String status;
    
    private Long confRank;
    
    private Integer decimal;
    
    private String belongsCat;
    
    private String bankEmails;
    
    private String bankShortName;
    
    private Integer managerAccountAllow;
    
    private Integer userAccountAllow;
    
    private boolean finestUser;
    
    private boolean createByInternal;
    
    private boolean updateByInternal;
    
    private boolean deleteByInternal;
    
    private String label;
    
}