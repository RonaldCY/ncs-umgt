package org.hkp.streams2.base.dto.internal_pics_user.create;

import lombok.Data;

import java.util.List;

/**
 * @author P1344351
 * @date 2025/5/7
 */
@Data
public class CreateUserProfileReq {
    private CreateUserProfile userInfo;
    private List<String> roleIdList;
}
