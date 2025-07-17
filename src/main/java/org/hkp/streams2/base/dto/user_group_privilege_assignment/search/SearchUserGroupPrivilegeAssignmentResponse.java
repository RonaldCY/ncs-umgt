package org.hkp.streams2.base.dto.user_group_privilege_assignment.search;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class SearchUserGroupPrivilegeAssignmentResponse {
    private List<SearchUserGroupPrivilegeAssignmentDTO> searchUserGroupPrivilegeAssignmentDTOList;
    private Integer count;
}