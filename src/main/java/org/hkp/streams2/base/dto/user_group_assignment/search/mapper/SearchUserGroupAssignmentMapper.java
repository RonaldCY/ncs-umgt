package org.hkp.streams2.base.dto.user_group_assignment.search.mapper;

import org.hkp.streams2.base.dto.user_group_assignment.search.SearchUserGroupAssignmentDTO;
import org.hkp.streams2.base.model.UserGroupAssignment;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SearchUserGroupAssignmentMapper {

    SearchUserGroupAssignmentMapper INSTANCE = Mappers.getMapper( SearchUserGroupAssignmentMapper.class );

    SearchUserGroupAssignmentDTO modelToResponse(UserGroupAssignment model);
}