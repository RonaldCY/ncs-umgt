package org.hkp.streams2.base.dto.pics_user_role.create.mapper;

import org.hkp.streams2.base.dto.pics_user_role.create.CreatePicsUserRoleRequest;
import org.hkp.streams2.base.dto.pics_user_role.create.CreatePicsUserRoleResponse;
import org.hkp.streams2.base.model.PicsUserRole;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CreatePicsUserRoleMapper {

    CreatePicsUserRoleMapper INSTANCE = Mappers.getMapper( CreatePicsUserRoleMapper.class );

    PicsUserRole dtoToModel(CreatePicsUserRoleRequest request);

    CreatePicsUserRoleResponse modelToResponse(PicsUserRole model);
}