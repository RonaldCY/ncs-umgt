package org.hkp.streams2.base.dto.config_table.search;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class SearchConfigTableResponse {
    private List<SearchConfigTableDTO> searchConfigTableDTOList;
    private Integer count;
}