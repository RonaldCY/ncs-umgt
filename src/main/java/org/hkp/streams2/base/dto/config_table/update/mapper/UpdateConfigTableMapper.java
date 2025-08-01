package org.hkp.streams2.base.dto.config_table.update.mapper;

import org.hkp.streams2.base.dto.config_table.update.UpdateConfigTableRequest;
import org.hkp.streams2.base.dto.config_table.update.UpdateConfigTableResponse;
import org.hkp.streams2.base.model.ConfigTable;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UpdateConfigTableMapper {

    UpdateConfigTableMapper INSTANCE = Mappers.getMapper( UpdateConfigTableMapper.class );

    ConfigTable dtoToModel(UpdateConfigTableRequest request);

    UpdateConfigTableResponse modelToResponse(ConfigTable model);
}