package org.hkp.streams2.base.model;

import lombok.Data;
import java.util.Date;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Data
public class Function extends Entity {
    
    private String functionId;
    
    private String functionName;
    
    private String functionDesc;

    private String functionEditMode;

    private String functionType;
}