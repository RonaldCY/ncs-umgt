package org.hkp.streams2.base.dto.internal_no_pics_user.update;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UpdateInternalNoPicsUserRequest {
    
        private Long id;

        private String officerUi;

        private String officerName;

        private String status;

        private String email;

        private Integer securityLevel;

        private String post;

        private LocalDateTime updateTime;

        private String createByType;

        private String updateByType;

        private String deleteByType;
}