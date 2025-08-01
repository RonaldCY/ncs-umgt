package org.hkp.streams2.base.dto.staff_user_role.search;

import lombok.Getter;
import lombok.AllArgsConstructor;
import java.util.Date;
import java.util.List;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class SearchStaffUserRoleResponse {
    private List<SearchStaffUserRoleDTO> searchStaffUserRoleDTOList;
    private Integer count;
}