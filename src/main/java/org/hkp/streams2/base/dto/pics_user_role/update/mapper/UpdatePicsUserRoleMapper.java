package org.hkp.streams2.base.dto.pics_user_role.update.mapper;

import org.hkp.streams2.base.dto.pics_user_role.update.UpdatePicsUserRoleRequest;
import org.hkp.streams2.base.dto.pics_user_role.update.UpdatePicsUserRoleResponse;
import org.hkp.streams2.base.model.PicsUserRole;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UpdatePicsUserRoleMapper {

    UpdatePicsUserRoleMapper INSTANCE = Mappers.getMapper( UpdatePicsUserRoleMapper.class );

    PicsUserRole dtoToModel(UpdatePicsUserRoleRequest request);

    UpdatePicsUserRoleResponse modelToResponse(PicsUserRole model);
}