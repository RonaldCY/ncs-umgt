package org.hkp.streams2.base.dto.user_group_privilege_assignment.search.mapper;

import org.hkp.streams2.base.dto.user_group_privilege_assignment.search.SearchUserGroupPrivilegeAssignmentDTO;
import org.hkp.streams2.base.model.UserGroupPrivilegeAssignment;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SearchUserGroupPrivilegeAssignmentMapper {

    SearchUserGroupPrivilegeAssignmentMapper INSTANCE = Mappers.getMapper( SearchUserGroupPrivilegeAssignmentMapper.class );

    SearchUserGroupPrivilegeAssignmentDTO modelToResponse(UserGroupPrivilegeAssignment model);
}