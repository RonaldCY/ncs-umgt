package org.hkp.streams2.base.dto.user.search;

import lombok.Data;

@Data
public class ExternalUserPrivilege {
    private Integer accId;
    private boolean canView;
    private boolean canCreate;
    private boolean canEdit;
    private boolean canDelete;
    private String functionCode;
}
