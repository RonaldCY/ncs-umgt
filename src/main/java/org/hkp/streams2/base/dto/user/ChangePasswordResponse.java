package org.hkp.streams2.base.dto.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChangePasswordResponse {
    private Long userId;

    private String email;

    private String oldPassword;

    private String newPassword;

    private String newPasswordReType;
}
