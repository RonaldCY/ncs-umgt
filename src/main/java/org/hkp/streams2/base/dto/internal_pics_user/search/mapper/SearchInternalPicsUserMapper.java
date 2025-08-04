package org.hkp.streams2.base.dto.internal_pics_user.search.mapper;

import org.hkp.streams2.base.dto.internal_pics_user.search.SearchInternalPicsUserDTO;
import org.hkp.streams2.base.model.InternalPicsUser;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SearchInternalPicsUserMapper {

    SearchInternalPicsUserMapper INSTANCE = Mappers.getMapper( SearchInternalPicsUserMapper.class );

    SearchInternalPicsUserDTO modelToResponse(InternalPicsUser model);
}