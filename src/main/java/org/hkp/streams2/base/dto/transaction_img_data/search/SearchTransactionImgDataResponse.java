package org.hkp.streams2.base.dto.transaction_img_data.search;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class SearchTransactionImgDataResponse {
    private List<SearchTransactionImgDataDTO> searchTransactionImgDataDTOList;
    private Integer count;
}