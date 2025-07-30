package org.hkp.streams2.base.dto.staff_user_role.create.mapper;

import org.hkp.streams2.base.dto.staff_user_role.create.CreateStaffUserRoleRequest;
import org.hkp.streams2.base.dto.staff_user_role.create.CreateStaffUserRoleResponse;
import org.hkp.streams2.base.model.StaffUserRole;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CreateStaffUserRoleMapper {

    CreateStaffUserRoleMapper INSTANCE = Mappers.getMapper( CreateStaffUserRoleMapper.class );

    StaffUserRole dtoToModel(CreateStaffUserRoleRequest request);

    CreateStaffUserRoleResponse modelToResponse(StaffUserRole model);
}