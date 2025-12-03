package org.hkp.streams2.base.dto.maintenance_alert.create.mapper;

import org.hkp.streams2.base.dto.maintenance_alert.create.CreateMaintenanceAlertRequest;
import org.hkp.streams2.base.dto.maintenance_alert.create.CreateMaintenanceAlertResponse;
import org.hkp.streams2.base.model.MaintenanceAlert;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CreateMaintenanceAlertMapper {

    CreateMaintenanceAlertMapper INSTANCE = Mappers.getMapper( CreateMaintenanceAlertMapper.class );

    MaintenanceAlert dtoToModel(CreateMaintenanceAlertRequest request);

    CreateMaintenanceAlertResponse modelToResponse(MaintenanceAlert model);
}