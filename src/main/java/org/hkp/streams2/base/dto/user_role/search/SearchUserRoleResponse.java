package org.hkp.streams2.base.dto.user_role.search;

import lombok.Getter;
import lombok.AllArgsConstructor;
import java.util.Date;
import java.util.List;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class SearchUserRoleResponse {
    private List<SearchUserRoleDTO> searchUserRoleDTOList;
    private Integer count;
}