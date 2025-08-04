package org.hkp.streams2.base.dto.internal_no_pics_user.update.mapper;

import org.hkp.streams2.base.dto.internal_no_pics_user.update.UpdateInternalNoPicsUserRequest;
import org.hkp.streams2.base.dto.internal_no_pics_user.update.UpdateInternalNoPicsUserResponse;
import org.hkp.streams2.base.model.InternalNoPicsUser;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UpdateInternalNoPicsUserMapper {

    UpdateInternalNoPicsUserMapper INSTANCE = Mappers.getMapper( UpdateInternalNoPicsUserMapper.class );

    InternalNoPicsUser dtoToModel(UpdateInternalNoPicsUserRequest request);

    UpdateInternalNoPicsUserResponse modelToResponse(InternalNoPicsUser model);
}