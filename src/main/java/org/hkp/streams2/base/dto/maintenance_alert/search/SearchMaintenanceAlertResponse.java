package org.hkp.streams2.base.dto.maintenance_alert.search;

import lombok.Getter;
import lombok.AllArgsConstructor;
import java.util.Date;
import java.util.List;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class SearchMaintenanceAlertResponse {
    private List<SearchMaintenanceAlertDTO> searchMaintenanceAlertDTOList;
    private Integer count;
}