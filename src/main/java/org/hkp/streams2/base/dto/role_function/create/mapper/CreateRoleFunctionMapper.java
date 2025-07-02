package org.hkp.streams2.base.dto.role_function.create.mapper;

import org.hkp.streams2.base.dto.role_function.create.CreateRoleFunctionRequest;
import org.hkp.streams2.base.dto.role_function.create.CreateRoleFunctionResponse;
import org.hkp.streams2.base.model.RoleFunction;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CreateRoleFunctionMapper {

    CreateRoleFunctionMapper INSTANCE = Mappers.getMapper( CreateRoleFunctionMapper.class );

    RoleFunction dtoToModel(CreateRoleFunctionRequest request);

    CreateRoleFunctionResponse modelToResponse(RoleFunction model);
}