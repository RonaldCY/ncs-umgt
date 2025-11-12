package org.hkp.streams2.base.dto.user.search;

import lombok.Data;
import org.hkp.streams2.base.dto.internal_pics_user.PrivilegeItem;

import java.util.Map;


@Data
public class ExternalUserInfo {

    private Long accId;

    private String accUi;

    private String accName;

    private String instId;

    private String ddlIndustryCategory;

    private String organName;

    private String status;

    private Map<String, PrivilegeItem> privilegeMap;

    private String loginType;

    private String email;

    private String phoneNumber;

    private String fax;

    private String createByType;

    private String updateByType;

    private String deleteByType;
}
