package org.hkp.streams2.base.dto.no_pics_user_role.search.mapper;

import org.hkp.streams2.base.dto.no_pics_user_role.search.SearchNoPicsUserRoleDTO;
import org.hkp.streams2.base.model.NoPicsUserRole;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SearchNoPicsUserRoleMapper {

    SearchNoPicsUserRoleMapper INSTANCE = Mappers.getMapper( SearchNoPicsUserRoleMapper.class );

    SearchNoPicsUserRoleDTO modelToResponse(NoPicsUserRole model);
}