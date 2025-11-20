package org.hkp.streams2.base.dto.streams2_org.create;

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
public class CreateStreams2OrgRequest {
    
    private String name;
    private String institutionStr;
    private String industryCategory;
    
    private String status;
    
}