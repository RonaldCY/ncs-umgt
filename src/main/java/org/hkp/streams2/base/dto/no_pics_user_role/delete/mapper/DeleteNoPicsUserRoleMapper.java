package org.hkp.streams2.base.dto.no_pics_user_role.delete.mapper;

import org.hkp.streams2.base.dto.no_pics_user_role.delete.DeleteNoPicsUserRoleRequest;
import org.hkp.streams2.base.dto.no_pics_user_role.delete.DeleteNoPicsUserRoleResponse;
import org.hkp.streams2.base.model.NoPicsUserRole;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DeleteNoPicsUserRoleMapper {

    DeleteNoPicsUserRoleMapper INSTANCE = Mappers.getMapper( DeleteNoPicsUserRoleMapper.class );

    NoPicsUserRole dtoToModel(DeleteNoPicsUserRoleRequest request);

    DeleteNoPicsUserRoleResponse modelToResponse(NoPicsUserRole model);
}