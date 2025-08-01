package org.hkp.streams2.base.dto.config_table.delete.mapper;

import org.hkp.streams2.base.dto.config_table.delete.DeleteConfigTableRequest;
import org.hkp.streams2.base.dto.config_table.delete.DeleteConfigTableResponse;
import org.hkp.streams2.base.model.ConfigTable;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DeleteConfigTableMapper {

    DeleteConfigTableMapper INSTANCE = Mappers.getMapper( DeleteConfigTableMapper.class );

    ConfigTable dtoToModel(DeleteConfigTableRequest request);

    DeleteConfigTableResponse modelToResponse(ConfigTable model);
}