package org.hkp.streams2.base.dto.role.search;

import lombok.Getter;
import lombok.AllArgsConstructor;
import java.util.Date;
import java.util.List;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class SearchRoleResponse {
    private List<SearchRoleDTO> searchRoleDTOList;
    private Integer count;
}