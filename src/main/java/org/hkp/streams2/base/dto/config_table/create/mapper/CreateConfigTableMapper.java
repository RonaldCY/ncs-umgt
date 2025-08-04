package org.hkp.streams2.base.dto.config_table.create.mapper;

import org.hkp.streams2.base.dto.config_table.create.CreateConfigTableRequest;
import org.hkp.streams2.base.dto.config_table.create.CreateConfigTableResponse;
import org.hkp.streams2.base.model.ConfigTable;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CreateConfigTableMapper {

    CreateConfigTableMapper INSTANCE = Mappers.getMapper( CreateConfigTableMapper.class );

    ConfigTable dtoToModel(CreateConfigTableRequest request);

    CreateConfigTableResponse modelToResponse(ConfigTable model);
}