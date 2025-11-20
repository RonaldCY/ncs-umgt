package org.hkp.streams2.base.dto.streams2_org.create;

import lombok.Data;

import java.util.Map;
import java.util.Date;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Data
public class CreateStreams2OrgResponse {
    
        private Integer id;
        private String institutionStr;
        private String name;
    
        private String industryCategory;
    
        private String status;
    
        private LocalDateTime createTime;
    
        private String createBy;
    
        private LocalDateTime updateTime;
    
        private String updateBy;
    
        private boolean deleted;
    
        private LocalDateTime deleteTime;
    
        private String deleteBy;
    
}