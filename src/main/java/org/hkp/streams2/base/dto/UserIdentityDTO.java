package org.hkp.streams2.base.dto;

import lombok.Data;

@Data
public class UserIdentityDTO {

    private Integer accId;

    private String accUi;

    private String accName = "xxxxx";

    private String loginType;
}
