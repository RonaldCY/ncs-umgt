package org.hkp.streams2.base.dto.user_group.update.mapper;

import org.hkp.streams2.base.dto.user_group.update.UpdateUserGroupRequest;
import org.hkp.streams2.base.dto.user_group.update.UpdateUserGroupResponse;
import org.hkp.streams2.base.model.UserGroup;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UpdateUserGroupMapper {

    UpdateUserGroupMapper INSTANCE = Mappers.getMapper( UpdateUserGroupMapper.class );

    UserGroup dtoToModel(UpdateUserGroupRequest request);

    UpdateUserGroupResponse modelToResponse(UserGroup model);
}