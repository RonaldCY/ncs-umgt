package org.hkp.streams2.base.dto.function.delete;

import lombok.Data;
import org.hkp.streams2.base.criteria.Criteria;

import java.util.Map;
import java.util.Date;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Data
public class DeleteFunctionResponse {
    
        private Long id;
    
        private String functionId;
    
        private String functionName;
    
        private String functionDesc;

        private String functionEditMode;

        private String functionType;
    
        private LocalDateTime createTime;
    
        private String createBy;
    
        private LocalDateTime updateTime;
    
        private String updateBy;
    
        private boolean deleted;
    
        private LocalDateTime deleteTime;
    
        private String deleteBy;
    
}