package org.hkp.streams2.base.dto.user_group_privilege_assignment.create.mapper;

import org.hkp.streams2.base.dto.user_group_privilege_assignment.create.CreateUserGroupPrivilegeAssignmentRequest;
import org.hkp.streams2.base.dto.user_group_privilege_assignment.create.CreateUserGroupPrivilegeAssignmentResponse;
import org.hkp.streams2.base.model.UserGroupPrivilegeAssignment;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CreateUserGroupPrivilegeAssignmentMapper {

    CreateUserGroupPrivilegeAssignmentMapper INSTANCE = Mappers.getMapper( CreateUserGroupPrivilegeAssignmentMapper.class );

    UserGroupPrivilegeAssignment dtoToModel(CreateUserGroupPrivilegeAssignmentRequest request);

    CreateUserGroupPrivilegeAssignmentResponse modelToResponse(UserGroupPrivilegeAssignment model);
}