package org.hkp.streams2.base.dto.internal_pics_user.delete.mapper;

import org.hkp.streams2.base.dto.internal_pics_user.delete.DeleteInternalPicsUserRequest;
import org.hkp.streams2.base.dto.internal_pics_user.delete.DeleteInternalPicsUserResponse;
import org.hkp.streams2.base.model.InternalPicsUser;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DeleteInternalPicsUserMapper {

    DeleteInternalPicsUserMapper INSTANCE = Mappers.getMapper( DeleteInternalPicsUserMapper.class );

    InternalPicsUser dtoToModel(DeleteInternalPicsUserRequest request);

    DeleteInternalPicsUserResponse modelToResponse(InternalPicsUser model);
}