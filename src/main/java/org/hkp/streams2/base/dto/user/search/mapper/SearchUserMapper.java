package org.hkp.streams2.base.dto.user.search.mapper;

import org.hkp.streams2.base.dto.user.search.SearchUserDTO;
import org.hkp.streams2.base.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SearchUserMapper {

    SearchUserMapper INSTANCE = Mappers.getMapper( SearchUserMapper.class );

    SearchUserDTO modelToResponse(User model);
}