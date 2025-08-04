package org.hkp.streams2.base.dto.user_group_assignment.search;

import lombok.Getter;
import lombok.AllArgsConstructor;

import java.util.List;

@Getter
@AllArgsConstructor
public class SearchUserGroupAssignmentResponse {
    private List<SearchUserGroupAssignmentDTO> searchUserGroupAssignmentDTOList;
    private Integer count;
}