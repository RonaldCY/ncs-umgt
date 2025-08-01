package org.hkp.streams2.base.dto.internal_no_pics_user.search.mapper;

import org.hkp.streams2.base.dto.internal_no_pics_user.search.SearchInternalNoPicsUserDTO;
import org.hkp.streams2.base.model.InternalNoPicsUser;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SearchInternalNoPicsUserMapper {

    SearchInternalNoPicsUserMapper INSTANCE = Mappers.getMapper( SearchInternalNoPicsUserMapper.class );

    SearchInternalNoPicsUserDTO modelToResponse(InternalNoPicsUser model);
}