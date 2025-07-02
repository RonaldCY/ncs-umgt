package org.hkp.streams2.base.dto.function.search.mapper;

import org.hkp.streams2.base.dto.function.search.SearchFunctionDTO;
import org.hkp.streams2.base.model.Function;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SearchFunctionMapper {

    SearchFunctionMapper INSTANCE = Mappers.getMapper( SearchFunctionMapper.class );

    SearchFunctionDTO modelToResponse(Function model);
}