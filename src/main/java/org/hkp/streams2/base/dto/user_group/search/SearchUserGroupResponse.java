package org.hkp.streams2.base.dto.user_group.search;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class SearchUserGroupResponse {
    private List<SearchUserGroupDTO> searchUserGroupDTOList;
    private Integer count;
}