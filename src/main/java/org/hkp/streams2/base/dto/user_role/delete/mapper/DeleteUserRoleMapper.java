package org.hkp.streams2.base.dto.user_role.delete.mapper;

import org.hkp.streams2.base.dto.user_role.delete.DeleteUserRoleRequest;
import org.hkp.streams2.base.dto.user_role.delete.DeleteUserRoleResponse;
import org.hkp.streams2.base.model.UserRole;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DeleteUserRoleMapper {

    DeleteUserRoleMapper INSTANCE = Mappers.getMapper( DeleteUserRoleMapper.class );

    UserRole dtoToModel(DeleteUserRoleRequest request);

    DeleteUserRoleResponse modelToResponse(UserRole model);
}