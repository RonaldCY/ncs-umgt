package org.hkp.streams2.base.dto.role_function.search.mapper;

import org.hkp.streams2.base.dto.role_function.search.SearchRoleFunctionDTO;
import org.hkp.streams2.base.model.RoleFunction;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SearchRoleFunctionMapper {

    SearchRoleFunctionMapper INSTANCE = Mappers.getMapper( SearchRoleFunctionMapper.class );

    SearchRoleFunctionDTO modelToResponse(RoleFunction model);
}