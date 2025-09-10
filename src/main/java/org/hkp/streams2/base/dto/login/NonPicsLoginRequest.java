package org.hkp.streams2.base.dto.login;

import lombok.Data;

@Data
public class NonPicsLoginRequest {
    private Long internalNoPicsUserId;
    private String caseRef;

    private String otp;
}
