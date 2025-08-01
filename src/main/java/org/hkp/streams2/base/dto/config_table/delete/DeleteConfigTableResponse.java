package org.hkp.streams2.base.dto.config_table.delete;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DeleteConfigTableResponse {
    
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