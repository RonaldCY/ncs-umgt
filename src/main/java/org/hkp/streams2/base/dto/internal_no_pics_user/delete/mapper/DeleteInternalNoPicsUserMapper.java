package org.hkp.streams2.base.dto.internal_no_pics_user.delete.mapper;

import org.hkp.streams2.base.dto.internal_no_pics_user.delete.DeleteInternalNoPicsUserRequest;
import org.hkp.streams2.base.dto.internal_no_pics_user.delete.DeleteInternalNoPicsUserResponse;
import org.hkp.streams2.base.model.InternalNoPicsUser;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DeleteInternalNoPicsUserMapper {

    DeleteInternalNoPicsUserMapper INSTANCE = Mappers.getMapper( DeleteInternalNoPicsUserMapper.class );

    InternalNoPicsUser dtoToModel(DeleteInternalNoPicsUserRequest request);

    DeleteInternalNoPicsUserResponse modelToResponse(InternalNoPicsUser model);
}