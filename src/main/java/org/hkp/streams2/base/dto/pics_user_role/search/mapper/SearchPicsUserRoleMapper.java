package org.hkp.streams2.base.dto.pics_user_role.search.mapper;

import org.hkp.streams2.base.dto.pics_user_role.search.SearchPicsUserRoleDTO;
import org.hkp.streams2.base.model.PicsUserRole;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SearchPicsUserRoleMapper {

    SearchPicsUserRoleMapper INSTANCE = Mappers.getMapper( SearchPicsUserRoleMapper.class );

    SearchPicsUserRoleDTO modelToResponse(PicsUserRole model);
}