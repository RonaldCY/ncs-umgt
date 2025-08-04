package org.hkp.streams2.base.dto.user_group_privilege_assignment.update.mapper;

import org.hkp.streams2.base.dto.user_group_privilege_assignment.update.UpdateUserGroupPrivilegeAssignmentRequest;
import org.hkp.streams2.base.dto.user_group_privilege_assignment.update.UpdateUserGroupPrivilegeAssignmentResponse;
import org.hkp.streams2.base.model.UserGroupPrivilegeAssignment;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UpdateUserGroupPrivilegeAssignmentMapper {

    UpdateUserGroupPrivilegeAssignmentMapper INSTANCE = Mappers.getMapper( UpdateUserGroupPrivilegeAssignmentMapper.class );

    UserGroupPrivilegeAssignment dtoToModel(UpdateUserGroupPrivilegeAssignmentRequest request);

    UpdateUserGroupPrivilegeAssignmentResponse modelToResponse(UserGroupPrivilegeAssignment model);
}