package org.hkp.streams2.base.model;

import lombok.Data;
import java.util.Date;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Data
public class Streams2Org extends Entity {
    
    private String name;

    private String institutionStr;

    private String industryCategory;
    
    private String status;
    
}