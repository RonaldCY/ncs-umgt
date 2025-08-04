package org.hkp.streams2.base.dto.user_group.search.mapper;

import org.hkp.streams2.base.dto.user_group.search.SearchUserGroupDTO;
import org.hkp.streams2.base.model.UserGroup;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SearchUserGroupMapper {

    SearchUserGroupMapper INSTANCE = Mappers.getMapper( SearchUserGroupMapper.class );

    SearchUserGroupDTO modelToResponse(UserGroup model);
}