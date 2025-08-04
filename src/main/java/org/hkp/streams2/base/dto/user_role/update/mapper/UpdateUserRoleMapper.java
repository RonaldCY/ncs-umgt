package org.hkp.streams2.base.dto.user_role.update.mapper;

import org.hkp.streams2.base.dto.user_role.update.UpdateUserRoleRequest;
import org.hkp.streams2.base.dto.user_role.update.UpdateUserRoleResponse;
import org.hkp.streams2.base.model.UserRole;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UpdateUserRoleMapper {

    UpdateUserRoleMapper INSTANCE = Mappers.getMapper( UpdateUserRoleMapper.class );

    UserRole dtoToModel(UpdateUserRoleRequest request);

    UpdateUserRoleResponse modelToResponse(UserRole model);
}