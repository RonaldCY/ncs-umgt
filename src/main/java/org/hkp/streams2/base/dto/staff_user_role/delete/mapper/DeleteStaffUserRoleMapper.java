package org.hkp.streams2.base.dto.staff_user_role.delete.mapper;

import org.hkp.streams2.base.dto.staff_user_role.delete.DeleteStaffUserRoleRequest;
import org.hkp.streams2.base.dto.staff_user_role.delete.DeleteStaffUserRoleResponse;
import org.hkp.streams2.base.model.StaffUserRole;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DeleteStaffUserRoleMapper {

    DeleteStaffUserRoleMapper INSTANCE = Mappers.getMapper( DeleteStaffUserRoleMapper.class );

    StaffUserRole dtoToModel(DeleteStaffUserRoleRequest request);

    DeleteStaffUserRoleResponse modelToResponse(StaffUserRole model);
}