package org.hkp.streams2.base.dto.role.search;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchRoleFunctionList {
    private Long id;

    private Long roleId;

    private String functionId;

    private String functionCode;

    private String functionDesc;

    private String functionEditMode;

    private String functionType;

    private boolean canView;

    private boolean canCreate;

    private boolean canEdit;

    private boolean canDelete;

    private boolean hasViewPermission;

    private boolean hasCreatePermission;

    private boolean hasUpdatePermission;

    private boolean hasDeletePermission;
}
