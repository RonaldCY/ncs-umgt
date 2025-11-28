package org.hkp.streams2.base.dto.maintenance_alert.search.mapper;

import org.hkp.streams2.base.dto.maintenance_alert.search.SearchMaintenanceAlertDTO;
import org.hkp.streams2.base.model.MaintenanceAlert;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SearchMaintenanceAlertMapper {

    SearchMaintenanceAlertMapper INSTANCE = Mappers.getMapper( SearchMaintenanceAlertMapper.class );

    SearchMaintenanceAlertDTO modelToResponse(MaintenanceAlert model);
}