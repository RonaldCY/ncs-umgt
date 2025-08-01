package org.hkp.streams2.base.dto.user_role.create.mapper;

import org.hkp.streams2.base.dto.user_role.create.CreateUserRoleRequest;
import org.hkp.streams2.base.dto.user_role.create.CreateUserRoleResponse;
import org.hkp.streams2.base.model.UserRole;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CreateUserRoleMapper {

    CreateUserRoleMapper INSTANCE = Mappers.getMapper( CreateUserRoleMapper.class );

    UserRole dtoToModel(CreateUserRoleRequest request);

    CreateUserRoleResponse modelToResponse(UserRole model);
}