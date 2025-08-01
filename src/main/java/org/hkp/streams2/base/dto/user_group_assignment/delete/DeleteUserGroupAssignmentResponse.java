package org.hkp.streams2.base.dto.user_group_assignment.delete;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DeleteUserGroupAssignmentResponse {
    
        private Long id;
    
        private Long userGroupId;
    
        private Long userId;
    
        private Integer akPost;
    
        private LocalDateTime createTime;
    
        private String createBy;
    
        private boolean createByInternal;
    
        private LocalDateTime updateTime;
    
        private String updateBy;
    
        private boolean updateByInternal;
    
        private boolean deleted;
    
        private LocalDateTime deleteTime;
    
        private String deleteBy;
    
        private boolean deletedByInternal;
    
}