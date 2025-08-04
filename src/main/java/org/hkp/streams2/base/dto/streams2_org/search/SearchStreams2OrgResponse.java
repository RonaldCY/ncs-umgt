package org.hkp.streams2.base.dto.streams2_org.search;

import lombok.Getter;
import lombok.AllArgsConstructor;
import java.util.Date;
import java.util.List;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class SearchStreams2OrgResponse {
    private List<SearchStreams2OrgDTO> searchStreams2OrgDTOList;
    private Integer count;
}