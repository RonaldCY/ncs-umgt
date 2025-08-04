package org.hkp.streams2.base.dto.role.create.mapper;

import org.hkp.streams2.base.dto.role.create.CreateRoleAndFunctionRequest;
import org.hkp.streams2.base.dto.role.create.CreateRoleRequest;
import org.hkp.streams2.base.dto.role.create.CreateRoleResponse;
import org.hkp.streams2.base.dto.role.update.UpdateRoleAndFunctionRequest;
import org.hkp.streams2.base.model.Role;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CreateRoleMapper {

    CreateRoleMapper INSTANCE = Mappers.getMapper( CreateRoleMapper.class );

    Role dtoToModel(CreateRoleRequest request);

    Role dtoToModel(CreateRoleAndFunctionRequest request);
    UpdateRoleAndFunctionRequest dtoToUpdateModel(CreateRoleAndFunctionRequest request);
    CreateRoleResponse modelToResponse(Role model);
}