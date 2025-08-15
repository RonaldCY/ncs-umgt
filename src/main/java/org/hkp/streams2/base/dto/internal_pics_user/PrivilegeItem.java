package org.hkp.streams2.base.dto.internal_pics_user;

import lombok.Data;

@Data
public class PrivilegeItem {
    private boolean canView;
    private boolean canCreate;
    private boolean canEdit;
    private boolean canDelete;
}
