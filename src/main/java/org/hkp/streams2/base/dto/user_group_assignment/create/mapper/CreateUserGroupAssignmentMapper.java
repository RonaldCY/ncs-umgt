package org.hkp.streams2.base.dto.user_group_assignment.create.mapper;

import org.hkp.streams2.base.dto.user_group_assignment.create.CreateUserGroupAssignmentRequest;
import org.hkp.streams2.base.dto.user_group_assignment.create.CreateUserGroupAssignmentResponse;
import org.hkp.streams2.base.model.UserGroupAssignment;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CreateUserGroupAssignmentMapper {

    CreateUserGroupAssignmentMapper INSTANCE = Mappers.getMapper( CreateUserGroupAssignmentMapper.class );

    UserGroupAssignment dtoToModel(CreateUserGroupAssignmentRequest request);

    CreateUserGroupAssignmentResponse modelToResponse(UserGroupAssignment model);
}