package org.hkp.streams2.base.dto.internal_no_pics_user.create;

import lombok.Data;
import org.hkp.streams2.base.model.InternalNoPicsUser;

import java.util.List;

@Data
public class CreateInternalNoPicsUserReq {
    private InternalNoPicsUser userInfo;

    private List<String> roleIdList;
}
