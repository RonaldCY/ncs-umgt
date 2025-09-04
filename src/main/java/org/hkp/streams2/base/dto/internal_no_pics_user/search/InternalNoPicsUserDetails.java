package org.hkp.streams2.base.dto.internal_no_pics_user.search;

import lombok.Data;
import org.hkp.streams2.base.dto.internal_pics_user.search.InternalUserInfo;
import org.hkp.streams2.base.model.InternalNoPicsUser;

import java.util.List;

@Data
public class InternalNoPicsUserDetails {
    private InternalNoPicsUser internalNoPicsUserInfo;

    private List<Long> roleResultList;
}
