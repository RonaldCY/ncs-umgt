package org.hkp.streams2.base.dto.maintenance_alert_user_group.create.mapper;

import org.hkp.streams2.base.dto.maintenance_alert_user_group.create.CreateMaintenanceAlertUserGroupRequest;
import org.hkp.streams2.base.dto.maintenance_alert_user_group.create.CreateMaintenanceAlertUserGroupResponse;
import org.hkp.streams2.base.model.MaintenanceAlertUserGroup;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CreateMaintenanceAlertUserGroupMapper {

    CreateMaintenanceAlertUserGroupMapper INSTANCE = Mappers.getMapper( CreateMaintenanceAlertUserGroupMapper.class );

    MaintenanceAlertUserGroup dtoToModel(CreateMaintenanceAlertUserGroupRequest request);

    CreateMaintenanceAlertUserGroupResponse modelToResponse(MaintenanceAlertUserGroup model);
}