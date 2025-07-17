package org.hkp.streams2.base.dto.pics_user_role.search;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class SearchPicsUserRoleResponse {
    private List<SearchPicsUserRoleDTO> searchPicsUserRoleDTOList;
    private Integer count;
}