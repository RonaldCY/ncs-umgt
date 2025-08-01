package org.hkp.streams2.base.dto.config_table.search.mapper;

import org.hkp.streams2.base.dto.config_table.search.SearchConfigTableDTO;
import org.hkp.streams2.base.model.ConfigTable;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SearchConfigTableMapper {

    SearchConfigTableMapper INSTANCE = Mappers.getMapper( SearchConfigTableMapper.class );

    SearchConfigTableDTO modelToResponse(ConfigTable model);
}