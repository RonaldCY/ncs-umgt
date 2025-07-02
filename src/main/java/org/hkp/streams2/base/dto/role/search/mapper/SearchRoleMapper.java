package org.hkp.streams2.base.dto.role.search.mapper;

import org.hkp.streams2.base.dto.role.search.SearchRoleDTO;
import org.hkp.streams2.base.model.Role;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SearchRoleMapper {

    SearchRoleMapper INSTANCE = Mappers.getMapper( SearchRoleMapper.class );

    SearchRoleDTO modelToResponse(Role model);
}