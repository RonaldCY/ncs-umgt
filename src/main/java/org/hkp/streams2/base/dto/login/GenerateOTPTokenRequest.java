package org.hkp.streams2.base.dto.login;

import lombok.Data;

@Data
public class GenerateOTPTokenRequest {
    private String email;
    private String password;
    private String captcha;
}
