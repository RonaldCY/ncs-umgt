package org.hkp.streams2.base.dto.user;

import lombok.Data;

@Data
public class ExternalLoginRequest {
    private String otp;
    private String userId;
}
