package org.hkp.streams2.base.dto.pics_user_role.delete.mapper;

import org.hkp.streams2.base.dto.pics_user_role.delete.DeletePicsUserRoleRequest;
import org.hkp.streams2.base.dto.pics_user_role.delete.DeletePicsUserRoleResponse;
import org.hkp.streams2.base.model.PicsUserRole;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DeletePicsUserRoleMapper {

    DeletePicsUserRoleMapper INSTANCE = Mappers.getMapper( DeletePicsUserRoleMapper.class );

    PicsUserRole dtoToModel(DeletePicsUserRoleRequest request);

    DeletePicsUserRoleResponse modelToResponse(PicsUserRole model);
}