package org.hkp.streams2.base.dto.streams2_org.search;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.AccessLevel;
import java.time.LocalDateTime;
import org.hkp.streams2.base.util.DateTimeUtil;
import org.hkp.streams2.base.criteria.Criteria;

import java.util.Map;
import java.util.Date;
import java.math.BigDecimal;

@Data
public class SearchStreams2OrgRequest extends Criteria {
    
    private Integer id;
    private String institutionStr;
    private String name;
    
    private String industryCategory;
    
    private String status;
    
}