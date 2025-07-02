package org.hkp.streams2.base.dto.role_function.delete.mapper;

import org.hkp.streams2.base.dto.role_function.delete.DeleteRoleFunctionRequest;
import org.hkp.streams2.base.dto.role_function.delete.DeleteRoleFunctionResponse;
import org.hkp.streams2.base.model.RoleFunction;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DeleteRoleFunctionMapper {

    DeleteRoleFunctionMapper INSTANCE = Mappers.getMapper( DeleteRoleFunctionMapper.class );

    RoleFunction dtoToModel(DeleteRoleFunctionRequest request);

    DeleteRoleFunctionResponse modelToResponse(RoleFunction model);
}