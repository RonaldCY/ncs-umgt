package org.hkp.streams2.base.dto.maintenance_alert_user_group.search;

import lombok.Getter;
import lombok.AllArgsConstructor;
import java.util.Date;
import java.util.List;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class SearchMaintenanceAlertUserGroupResponse {
    private List<SearchMaintenanceAlertUserGroupDTO> searchMaintenanceAlertUserGroupDTOList;
    private Integer count;
}