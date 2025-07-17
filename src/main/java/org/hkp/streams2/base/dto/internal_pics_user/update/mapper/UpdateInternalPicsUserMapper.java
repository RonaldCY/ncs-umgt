package org.hkp.streams2.base.dto.internal_pics_user.update.mapper;

import org.hkp.streams2.base.dto.internal_pics_user.update.UpdateInternalPicsUserRequest;
import org.hkp.streams2.base.dto.internal_pics_user.update.UpdateInternalPicsUserResponse;
import org.hkp.streams2.base.model.InternalPicsUser;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UpdateInternalPicsUserMapper {

    UpdateInternalPicsUserMapper INSTANCE = Mappers.getMapper( UpdateInternalPicsUserMapper.class );

    InternalPicsUser dtoToModel(UpdateInternalPicsUserRequest request);

    UpdateInternalPicsUserResponse modelToResponse(InternalPicsUser model);
}