package org.hkp.streams2.base.dto.user_group_assignment.update.mapper;

import org.hkp.streams2.base.dto.user_group_assignment.update.UpdateUserGroupAssignmentRequest;
import org.hkp.streams2.base.dto.user_group_assignment.update.UpdateUserGroupAssignmentResponse;
import org.hkp.streams2.base.model.UserGroupAssignment;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UpdateUserGroupAssignmentMapper {

    UpdateUserGroupAssignmentMapper INSTANCE = Mappers.getMapper( UpdateUserGroupAssignmentMapper.class );

    UserGroupAssignment dtoToModel(UpdateUserGroupAssignmentRequest request);

    UpdateUserGroupAssignmentResponse modelToResponse(UserGroupAssignment model);
}