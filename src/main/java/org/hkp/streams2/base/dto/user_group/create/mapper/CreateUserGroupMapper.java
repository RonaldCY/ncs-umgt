package org.hkp.streams2.base.dto.user_group.create.mapper;

import org.hkp.streams2.base.dto.user_group.create.CreateUserGroupRequest;
import org.hkp.streams2.base.dto.user_group.create.CreateUserGroupResponse;
import org.hkp.streams2.base.model.UserGroup;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CreateUserGroupMapper {

    CreateUserGroupMapper INSTANCE = Mappers.getMapper( CreateUserGroupMapper.class );

    UserGroup dtoToModel(CreateUserGroupRequest request);

    CreateUserGroupResponse modelToResponse(UserGroup model);
}