package org.hkp.streams2.base.dto.maintenance_alert.update.mapper;

import org.hkp.streams2.base.dto.maintenance_alert.update.UpdateMaintenanceAlertRequest;
import org.hkp.streams2.base.dto.maintenance_alert.update.UpdateMaintenanceAlertResponse;
import org.hkp.streams2.base.model.MaintenanceAlert;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UpdateMaintenanceAlertMapper {

    UpdateMaintenanceAlertMapper INSTANCE = Mappers.getMapper( UpdateMaintenanceAlertMapper.class );

    MaintenanceAlert dtoToModel(UpdateMaintenanceAlertRequest request);

    UpdateMaintenanceAlertResponse modelToResponse(MaintenanceAlert model);
}