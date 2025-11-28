package org.hkp.streams2.base.dto.user.update;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UpdateUserRequest {
    
        private Long id;
    
        private String institutionId;

        private String staffName;
    
        private String email;

        private String fax;

        private String fileName;

        private String userCertS3Path;
    
        private String password;
    
        private String phoneNumber;
    
        private boolean locked;
    
        private Integer failedLoginAttempts;
    
        private String type;
    
        private String oneTimePwd;
    
        private LocalDateTime oneTimePwdExpireTime;
    
        private boolean disabled;
    
        private String accessToken;
    
        private LocalDateTime accessTokenExpireTime;
    
        private LocalDateTime lastLoginTime;
    
        private LocalDateTime currentLoginTime;
    
        private LocalDateTime pwdChangeTime;
    
        private boolean requirePwdChange;

        private String userType;

        private boolean createByInternal;
    
        private boolean updateByInternal;
    
        private boolean deletedByInternal;
    
        private String captchaWord;
    
        private LocalDateTime updateTime;
    
}