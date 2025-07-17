package org.hkp.streams2.base.dto.internal_no_pics_user.create.mapper;

import org.hkp.streams2.base.dto.internal_no_pics_user.create.CreateInternalNoPicsUserRequest;
import org.hkp.streams2.base.dto.internal_no_pics_user.create.CreateInternalNoPicsUserResponse;
import org.hkp.streams2.base.model.InternalNoPicsUser;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CreateInternalNoPicsUserMapper {

    CreateInternalNoPicsUserMapper INSTANCE = Mappers.getMapper( CreateInternalNoPicsUserMapper.class );

    InternalNoPicsUser dtoToModel(CreateInternalNoPicsUserRequest request);

    CreateInternalNoPicsUserResponse modelToResponse(InternalNoPicsUser model);
}