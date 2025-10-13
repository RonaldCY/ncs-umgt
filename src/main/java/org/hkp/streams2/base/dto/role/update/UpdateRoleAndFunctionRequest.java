package org.hkp.streams2.base.dto.role.update;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hkp.streams2.base.model.RoleFunction;

import java.time.LocalDateTime;
import java.util.List;

import static org.hkp.streams2.base.util.DateTimeUtil.formatterStringLocalDatetime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateRoleAndFunctionRequest {

    private Long id;

    private String roleName;

    private String roleDesc;

    private String status;

    private String roleType;

    private String staffInd;

    private String updateTime;

    private List<RoleFunction> functionList;

}
