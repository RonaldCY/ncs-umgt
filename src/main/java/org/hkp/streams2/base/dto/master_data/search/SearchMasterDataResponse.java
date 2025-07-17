package org.hkp.streams2.base.dto.master_data.search;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class SearchMasterDataResponse {
    private List<SearchMasterDataDTO> searchMasterDataDTOList;
    private Integer count;
}