package org.hkp.streams2.base.dto.user_role.search.mapper;

import org.hkp.streams2.base.dto.user_role.search.SearchUserRoleDTO;
import org.hkp.streams2.base.model.UserRole;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SearchUserRoleMapper {

    SearchUserRoleMapper INSTANCE = Mappers.getMapper( SearchUserRoleMapper.class );

    SearchUserRoleDTO modelToResponse(UserRole model);
}