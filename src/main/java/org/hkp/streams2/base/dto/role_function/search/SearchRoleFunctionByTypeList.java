package org.hkp.streams2.base.dto.role_function.search;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SearchRoleFunctionByTypeList {
    private Long id;

    private String functionId;

    private String functionName;

    private String functionEditMode;

    private String functionType;

    private String functionDesc;

    private boolean canView = false;

    private boolean canCreate = false;

    private boolean canEdit = false;

    private boolean canDelete = false;

    private boolean hasViewPermission;

    private boolean hasCreatePermission;

    private boolean hasUpdatePermission;

    private boolean hasDeletePermission;
}
