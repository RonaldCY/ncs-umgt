package org.hkp.streams2.base.dto.user_group.delete.mapper;

import org.hkp.streams2.base.dto.user_group.delete.DeleteUserGroupRequest;
import org.hkp.streams2.base.dto.user_group.delete.DeleteUserGroupResponse;
import org.hkp.streams2.base.model.UserGroup;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DeleteUserGroupMapper {

    DeleteUserGroupMapper INSTANCE = Mappers.getMapper( DeleteUserGroupMapper.class );

    UserGroup dtoToModel(DeleteUserGroupRequest request);

    DeleteUserGroupResponse modelToResponse(UserGroup model);
}