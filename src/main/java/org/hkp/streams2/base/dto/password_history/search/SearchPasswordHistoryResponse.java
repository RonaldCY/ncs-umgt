package org.hkp.streams2.base.dto.password_history.search;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class SearchPasswordHistoryResponse {
    private List<SearchPasswordHistoryDTO> searchPasswordHistoryDTOList;
    private Integer count;
}