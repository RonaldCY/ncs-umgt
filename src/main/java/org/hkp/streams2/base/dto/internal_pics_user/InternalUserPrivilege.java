package org.hkp.streams2.base.dto.internal_pics_user;

import lombok.Data;

@Data
public class InternalUserPrivilege {
    private Integer akPost;
    private boolean canView;
    private boolean canCreate;
    private boolean canEdit;
    private boolean canDelete;
    private String functionCode;
}
