package org.hkp.streams2.base.dto.streams2_org.update;

import lombok.Data;
import java.util.Map;
import java.util.Date;
import lombok.Getter;
import lombok.Setter;
import lombok.AccessLevel;
import java.time.LocalDateTime;
import org.hkp.streams2.base.util.DateTimeUtil;
import java.math.BigDecimal;

@Data
public class UpdateStreams2OrgRequest {
    
        private Long id;
        private String institutionStr;
        private String name;
    
        private String industryCategory;
    
        private String status;
    
        private LocalDateTime updateTime;
    
}