package org.hkp.streams2.base.dto.internal_no_pics_user.update;

import lombok.Data;

@Data
public class InternalNoPicsUserPrivilege {
    private Integer officerUi;
    private boolean canView;
    private boolean canCreate;
    private boolean canEdit;
    private boolean canDelete;
    private String functionCode;
}