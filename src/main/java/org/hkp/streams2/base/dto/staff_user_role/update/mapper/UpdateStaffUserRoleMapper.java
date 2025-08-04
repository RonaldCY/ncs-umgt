package org.hkp.streams2.base.dto.staff_user_role.update.mapper;

import org.hkp.streams2.base.dto.staff_user_role.update.UpdateStaffUserRoleRequest;
import org.hkp.streams2.base.dto.staff_user_role.update.UpdateStaffUserRoleResponse;
import org.hkp.streams2.base.model.StaffUserRole;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UpdateStaffUserRoleMapper {

    UpdateStaffUserRoleMapper INSTANCE = Mappers.getMapper( UpdateStaffUserRoleMapper.class );

    StaffUserRole dtoToModel(UpdateStaffUserRoleRequest request);

    UpdateStaffUserRoleResponse modelToResponse(StaffUserRole model);
}