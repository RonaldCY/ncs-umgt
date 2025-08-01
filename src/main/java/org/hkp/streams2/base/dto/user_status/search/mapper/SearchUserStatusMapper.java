package org.hkp.streams2.base.dto.user_status.search.mapper;

import org.hkp.streams2.base.dto.user_status.search.SearchUserStatusDTO;
import org.hkp.streams2.base.model.UserStatus;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SearchUserStatusMapper {

    SearchUserStatusMapper INSTANCE = Mappers.getMapper( SearchUserStatusMapper.class );

    SearchUserStatusDTO modelToResponse(UserStatus model);
}