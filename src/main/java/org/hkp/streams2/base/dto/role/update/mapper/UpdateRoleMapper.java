package org.hkp.streams2.base.dto.role.update.mapper;

import org.hkp.streams2.base.dto.role.update.UpdateRoleAndFunctionRequest;
import org.hkp.streams2.base.dto.role.update.UpdateRoleRequest;
import org.hkp.streams2.base.dto.role.update.UpdateRoleResponse;
import org.hkp.streams2.base.model.Role;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UpdateRoleMapper {

    UpdateRoleMapper INSTANCE = Mappers.getMapper( UpdateRoleMapper.class );

    Role dtoToModel(UpdateRoleRequest request);

    Role dtoToModel(UpdateRoleAndFunctionRequest request);

    UpdateRoleResponse modelToResponse(Role model);
}