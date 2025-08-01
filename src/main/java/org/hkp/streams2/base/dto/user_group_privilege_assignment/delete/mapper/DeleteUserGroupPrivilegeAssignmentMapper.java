package org.hkp.streams2.base.dto.user_group_privilege_assignment.delete.mapper;

import org.hkp.streams2.base.dto.user_group_privilege_assignment.delete.DeleteUserGroupPrivilegeAssignmentRequest;
import org.hkp.streams2.base.dto.user_group_privilege_assignment.delete.DeleteUserGroupPrivilegeAssignmentResponse;
import org.hkp.streams2.base.model.UserGroupPrivilegeAssignment;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DeleteUserGroupPrivilegeAssignmentMapper {

    DeleteUserGroupPrivilegeAssignmentMapper INSTANCE = Mappers.getMapper( DeleteUserGroupPrivilegeAssignmentMapper.class );

    UserGroupPrivilegeAssignment dtoToModel(DeleteUserGroupPrivilegeAssignmentRequest request);

    DeleteUserGroupPrivilegeAssignmentResponse modelToResponse(UserGroupPrivilegeAssignment model);
}