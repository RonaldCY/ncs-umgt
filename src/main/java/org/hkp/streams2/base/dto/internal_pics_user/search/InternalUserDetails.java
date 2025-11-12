package org.hkp.streams2.base.dto.internal_pics_user.search;

import lombok.Data;
import org.hkp.streams2.base.model.InternalPicsUser;

import java.util.List;

/**
 * @author P1344351
 * @date 2025/5/8
 */
@Data
public class InternalUserDetails {
    private InternalPicsUser internalUserInfo;
    private List<Long> roleResultList;
}
