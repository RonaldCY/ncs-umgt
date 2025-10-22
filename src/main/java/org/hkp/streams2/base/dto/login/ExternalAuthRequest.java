package org.hkp.streams2.base.dto.login;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ExternalAuthRequest {
    private String otp;
    private String userId;
}
