package org.hkp.streams2.base.dto.role.search;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchRoleDetailResult {
    private Long id;

    private String roleName;

    private String roleDesc;

    private String status;

    private String roleType;

    private String staffInd;

    private LocalDateTime updateTime;

    private List<SearchRoleFunctionList> functionList;
}
