package org.hkp.streams2.base.dto.master_data.update;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UpdateMasterDataResponse {
    
        private Long id;
    
        private String code;
    
        private String description;
    
        private String type;
    
        private String status;
    
        private Long confRank;
    
        private Integer decimal;
    
        private String belongsCat;
    
        private String bankEmails;
    
        private String bankShortName;
    
        private Integer managerAccountAllow;
    
        private Integer userAccountAllow;
    
        private LocalDateTime createTime;
    
        private String createBy;
    
        private LocalDateTime updateTime;
    
        private String updateBy;
    
        private boolean deleted;
    
        private LocalDateTime deleteTime;
    
        private String deleteBy;
    
        private boolean finestUser;
    
        private boolean createByInternal;
    
        private boolean updateByInternal;
    
        private boolean deleteByInternal;
    
        private String label;
    
}