package org.hkp.streams2.base.dto.maintenance_alert_user_group.delete.mapper;

import org.hkp.streams2.base.dto.maintenance_alert_user_group.delete.DeleteMaintenanceAlertUserGroupRequest;
import org.hkp.streams2.base.dto.maintenance_alert_user_group.delete.DeleteMaintenanceAlertUserGroupResponse;
import org.hkp.streams2.base.model.MaintenanceAlertUserGroup;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DeleteMaintenanceAlertUserGroupMapper {

    DeleteMaintenanceAlertUserGroupMapper INSTANCE = Mappers.getMapper( DeleteMaintenanceAlertUserGroupMapper.class );

    MaintenanceAlertUserGroup dtoToModel(DeleteMaintenanceAlertUserGroupRequest request);

    DeleteMaintenanceAlertUserGroupResponse modelToResponse(MaintenanceAlertUserGroup model);
}