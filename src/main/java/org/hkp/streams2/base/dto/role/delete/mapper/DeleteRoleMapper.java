package org.hkp.streams2.base.dto.role.delete.mapper;

import org.hkp.streams2.base.dto.role.delete.DeleteRoleRequest;
import org.hkp.streams2.base.dto.role.delete.DeleteRoleResponse;
import org.hkp.streams2.base.model.Role;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DeleteRoleMapper {

    DeleteRoleMapper INSTANCE = Mappers.getMapper( DeleteRoleMapper.class );

    Role dtoToModel(DeleteRoleRequest request);

    DeleteRoleResponse modelToResponse(Role model);
}