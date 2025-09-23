package org.hkp.streams2.base.dto.internal_pics_user.search;

import lombok.Data;
import org.hkp.streams2.base.dto.internal_pics_user.PrivilegeItem;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * @author P1344351
 * @date 2025/5/8
 */
@Data
public class InternalUserInfo {

    private Long accId;

    private String status;

    private String postingDesc;

    private Integer securityLevel;

    private Map<String, PrivilegeItem> privilegeMap;

    private String accUi;

    private String loginType;

    private String createByType;

    private String updateByType;

    private String deleteByType;
}
