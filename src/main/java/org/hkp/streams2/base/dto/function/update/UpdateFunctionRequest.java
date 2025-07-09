package org.hkp.streams2.base.dto.function.update;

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
public class UpdateFunctionRequest {
    
        private Long id;
    
        private String functionId;
    
        private String functionName;
    
        private String functionDesc;

        private String functionEditMode;

        private String functionType;
    
        private LocalDateTime updateTime;
    
}