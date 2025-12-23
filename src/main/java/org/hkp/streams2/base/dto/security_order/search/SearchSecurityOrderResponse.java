package org.hkp.streams2.base.dto.security_order.search;

import lombok.Getter;
import lombok.AllArgsConstructor;
import java.util.Date;
import java.util.List;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class SearchSecurityOrderResponse {
    private List<SearchSecurityOrderDTO> searchSecurityOrderDTOList;
    private Integer count;
}