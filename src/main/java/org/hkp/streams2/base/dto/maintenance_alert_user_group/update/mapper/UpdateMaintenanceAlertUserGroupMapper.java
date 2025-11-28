package org.hkp.streams2.base.dto.maintenance_alert_user_group.update.mapper;

import org.hkp.streams2.base.dto.maintenance_alert_user_group.update.UpdateMaintenanceAlertUserGroupRequest;
import org.hkp.streams2.base.dto.maintenance_alert_user_group.update.UpdateMaintenanceAlertUserGroupResponse;
import org.hkp.streams2.base.model.MaintenanceAlertUserGroup;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UpdateMaintenanceAlertUserGroupMapper {

    UpdateMaintenanceAlertUserGroupMapper INSTANCE = Mappers.getMapper( UpdateMaintenanceAlertUserGroupMapper.class );

    MaintenanceAlertUserGroup dtoToModel(UpdateMaintenanceAlertUserGroupRequest request);

    UpdateMaintenanceAlertUserGroupResponse modelToResponse(MaintenanceAlertUserGroup model);
}