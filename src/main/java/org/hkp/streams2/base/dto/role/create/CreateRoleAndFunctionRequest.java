package org.hkp.streams2.base.dto.role.create;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hkp.streams2.base.model.RoleFunction;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateRoleAndFunctionRequest {

    private String roleName;

    private String roleDesc;

    private String status;

    private String roleType;

    private String staffInd;

    private List<RoleFunction> functionList;
}
