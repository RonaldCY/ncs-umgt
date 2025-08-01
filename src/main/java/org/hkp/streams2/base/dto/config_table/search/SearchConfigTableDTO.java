package org.hkp.streams2.base.dto.config_table.search;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SearchConfigTableDTO {
  
    private String configKey;
  
    private String configType;
  
    private String configValue;
  
    private String remark1;
  
    private String remark2;
  
    private String remark3;
  
    private String remark4;
  
    private String remark5;
  
    private LocalDateTime createTime;
  
    private String createBy;
  
    private LocalDateTime updateTime;
  
    private String updateBy;
  
    private boolean deleted;
  
    private LocalDateTime deleteTime;
  
    private String deleteBy;
  
}