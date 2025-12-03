package org.hkp.streams2.base.dto.maintenance_alert_user_group.search.mapper;

import org.hkp.streams2.base.dto.maintenance_alert_user_group.search.SearchMaintenanceAlertUserGroupDTO;
import org.hkp.streams2.base.model.MaintenanceAlertUserGroup;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SearchMaintenanceAlertUserGroupMapper {

    SearchMaintenanceAlertUserGroupMapper INSTANCE = Mappers.getMapper( SearchMaintenanceAlertUserGroupMapper.class );

    SearchMaintenanceAlertUserGroupDTO modelToResponse(MaintenanceAlertUserGroup model);
}