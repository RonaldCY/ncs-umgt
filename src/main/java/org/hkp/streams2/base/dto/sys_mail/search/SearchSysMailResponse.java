package org.hkp.streams2.base.dto.sys_mail.search;

import lombok.Getter;
import lombok.AllArgsConstructor;
import java.util.Date;
import java.util.List;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class SearchSysMailResponse {
    private List<SearchSysMailDTO> searchSysMailDTOList;
    private Integer count;
}