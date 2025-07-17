package org.hkp.streams2.base.dto.user_group_assignment.delete.mapper;

import org.hkp.streams2.base.dto.user_group_assignment.delete.DeleteUserGroupAssignmentRequest;
import org.hkp.streams2.base.dto.user_group_assignment.delete.DeleteUserGroupAssignmentResponse;
import org.hkp.streams2.base.model.UserGroupAssignment;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DeleteUserGroupAssignmentMapper {

    DeleteUserGroupAssignmentMapper INSTANCE = Mappers.getMapper( DeleteUserGroupAssignmentMapper.class );

    UserGroupAssignment dtoToModel(DeleteUserGroupAssignmentRequest request);

    DeleteUserGroupAssignmentResponse modelToResponse(UserGroupAssignment model);
}