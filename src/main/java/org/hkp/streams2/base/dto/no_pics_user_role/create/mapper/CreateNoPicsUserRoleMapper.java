package org.hkp.streams2.base.dto.no_pics_user_role.create.mapper;

import org.hkp.streams2.base.dto.no_pics_user_role.create.CreateNoPicsUserRoleRequest;
import org.hkp.streams2.base.dto.no_pics_user_role.create.CreateNoPicsUserRoleResponse;
import org.hkp.streams2.base.model.NoPicsUserRole;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CreateNoPicsUserRoleMapper {

    CreateNoPicsUserRoleMapper INSTANCE = Mappers.getMapper( CreateNoPicsUserRoleMapper.class );

    NoPicsUserRole dtoToModel(CreateNoPicsUserRoleRequest request);

    CreateNoPicsUserRoleResponse modelToResponse(NoPicsUserRole model);
}