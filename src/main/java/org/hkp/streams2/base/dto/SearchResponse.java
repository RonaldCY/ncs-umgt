package org.hkp.streams2.base.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author P1344351
 * @date 2025/4/30
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SearchResponse<T> {
    private List<T> resultList;
    private Integer count;
}
