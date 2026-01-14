package org.hkp.streams2.base.dto.transaction_log.search;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class SearchTransactionLogResponse {
    private List<SearchTransactionLogDTO> searchTransactionLogDTOList;
    private Integer count;
}