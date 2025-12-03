package org.hkp.streams2.base.dto.maintenance_alert.delete.mapper;

import org.hkp.streams2.base.dto.maintenance_alert.delete.DeleteMaintenanceAlertRequest;
import org.hkp.streams2.base.dto.maintenance_alert.delete.DeleteMaintenanceAlertResponse;
import org.hkp.streams2.base.model.MaintenanceAlert;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DeleteMaintenanceAlertMapper {

    DeleteMaintenanceAlertMapper INSTANCE = Mappers.getMapper( DeleteMaintenanceAlertMapper.class );

    MaintenanceAlert dtoToModel(DeleteMaintenanceAlertRequest request);

    DeleteMaintenanceAlertResponse modelToResponse(MaintenanceAlert model);
}