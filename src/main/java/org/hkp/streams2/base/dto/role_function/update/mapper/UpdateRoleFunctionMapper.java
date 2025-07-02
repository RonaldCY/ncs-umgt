package org.hkp.streams2.base.dto.role_function.update.mapper;

import org.hkp.streams2.base.dto.role_function.update.UpdateRoleFunctionRequest;
import org.hkp.streams2.base.dto.role_function.update.UpdateRoleFunctionResponse;
import org.hkp.streams2.base.model.RoleFunction;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UpdateRoleFunctionMapper {

    UpdateRoleFunctionMapper INSTANCE = Mappers.getMapper( UpdateRoleFunctionMapper.class );

    RoleFunction dtoToModel(UpdateRoleFunctionRequest request);

    UpdateRoleFunctionResponse modelToResponse(RoleFunction model);
}