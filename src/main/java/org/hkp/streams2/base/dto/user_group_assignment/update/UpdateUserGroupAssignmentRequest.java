package org.hkp.streams2.base.dto.user_group_assignment.update;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UpdateUserGroupAssignmentRequest {
    
        private Long id;

        private Long userGroupId;

        private Long userId;

        private Integer akPost;
    
        private boolean createByInternal;
    
        private boolean updateByInternal;
    
        private boolean deletedByInternal;
    
        private LocalDateTime updateTime;
    
}