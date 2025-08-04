package org.hkp.streams2.base.dto.config_table.search;

import lombok.Data;
import org.hkp.streams2.base.criteria.Criteria;

@Data
public class SearchConfigTableRequest extends Criteria {
    
    private String configKey;
    
    private String configType;
    
    private String configValue;
    
    private String remark1;
    
    private String remark2;
    
    private String remark3;
    
    private String remark4;
    
    private String remark5;
    
}