package org.hkp.streams2.base.dto.user.create;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.hkp.streams2.base.model.UserGroup;
import org.hkp.streams2.base.util.UserPasswordEncoder;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateCorporateUserRequest {
    private Long id;
    private String institutionId;

    private String staffName;
    private String email;
    private String fax;
    private String userId;
    private String password;
    private String phoneNumber;
    private Boolean locked;
    private int failedLoginAttempts;

    private String type;
    private int oneTimePwd;
    private LocalDateTime oneTimePwdExpireTime;

    private Boolean disabled;
    private String accessToken;
    private LocalDateTime accessTokenExpireTime;
    private LocalDateTime lastLoginTime;
    private LocalDateTime currentLoginTime;
    private LocalDateTime pwdChangeTime;
    private boolean requirePwdChange;
    private String userType;

    private String loginId;

    private List<Long> userRoleList;
    private List<Long> staffUserRoleList;
    // add three flag to distinct a action done by internal/external
    private Boolean createByInternal;
    private Boolean updateByInternal;
    private Boolean deletedByInternal;

    private String fileName;

    private String userCertS3Path;
    private MultipartFile file;

    public void encodePasswordAndSetChangeFlag() {
        UserPasswordEncoder passwordEncoder = new UserPasswordEncoder();
        if(StringUtils.isNotBlank(this.password)){
            this.password = passwordEncoder.encode(this.password);
        }
        this.requirePwdChange = true;
        this.setPwdChangeTime(LocalDateTime.now());
    }

}
