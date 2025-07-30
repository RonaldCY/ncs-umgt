package org.hkp.streams2.base.dto.staff_user_role.search.mapper;

import org.hkp.streams2.base.dto.staff_user_role.search.SearchStaffUserRoleDTO;
import org.hkp.streams2.base.model.StaffUserRole;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SearchStaffUserRoleMapper {

    SearchStaffUserRoleMapper INSTANCE = Mappers.getMapper( SearchStaffUserRoleMapper.class );

    SearchStaffUserRoleDTO modelToResponse(StaffUserRole model);
}