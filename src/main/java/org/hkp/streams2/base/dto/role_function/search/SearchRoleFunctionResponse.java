package org.hkp.streams2.base.dto.role_function.search;

import lombok.Getter;
import lombok.AllArgsConstructor;
import java.util.Date;
import java.util.List;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class SearchRoleFunctionResponse {
    private List<SearchRoleFunctionDTO> searchRoleFunctionDTOList;
    private Integer count;
}