package org.hkp.streams2.base.dto.internal_no_pics_user.update;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UpdateInternalNoPicsUserResponse {
    
        private Long id;

        private String officerUi;

        private String officerName;

        private String status;

        private String email;

        private Integer securityLevel;

        private String post;
    
        private LocalDateTime createTime;
    
        private String createBy;
    
        private LocalDateTime updateTime;
    
        private String updateBy;
    
        private boolean deleted;
    
        private LocalDateTime deleteTime;
    
        private String deleteBy;

        private String createByType;

        private String updateByType;

        private String deleteByType;
}