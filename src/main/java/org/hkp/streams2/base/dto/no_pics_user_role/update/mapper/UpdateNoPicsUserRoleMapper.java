package org.hkp.streams2.base.dto.no_pics_user_role.update.mapper;

import org.hkp.streams2.base.dto.no_pics_user_role.update.UpdateNoPicsUserRoleRequest;
import org.hkp.streams2.base.dto.no_pics_user_role.update.UpdateNoPicsUserRoleResponse;
import org.hkp.streams2.base.model.NoPicsUserRole;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UpdateNoPicsUserRoleMapper {

    UpdateNoPicsUserRoleMapper INSTANCE = Mappers.getMapper( UpdateNoPicsUserRoleMapper.class );

    NoPicsUserRole dtoToModel(UpdateNoPicsUserRoleRequest request);

    UpdateNoPicsUserRoleResponse modelToResponse(NoPicsUserRole model);
}