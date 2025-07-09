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

    private boolean isCanView;

    private boolean isCanCreate;

    private boolean isCanEdit;

    private boolean isCanDelete;
}
