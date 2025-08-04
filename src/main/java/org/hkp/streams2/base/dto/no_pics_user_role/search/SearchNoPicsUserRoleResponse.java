package org.hkp.streams2.base.dto.no_pics_user_role.search;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class SearchNoPicsUserRoleResponse {
    private List<SearchNoPicsUserRoleDTO> searchNoPicsUserRoleDTOList;
    private Integer count;
}