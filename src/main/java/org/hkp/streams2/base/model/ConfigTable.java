package org.hkp.streams2.base.model;

import lombok.Data;

@Data
public class ConfigTable extends Entity {
    
    private String configKey;
    
    private String configType;
    
    private String configValue;
    
    private String remark1;
    
    private String remark2;
    
    private String remark3;
    
    private String remark4;
    
    private String remark5;
    
}