package org.hkp.streams2.base.dto.internal_pics_user.create.mapper;

import org.hkp.streams2.base.dto.internal_pics_user.create.CreateInternalPicsUserRequest;
import org.hkp.streams2.base.dto.internal_pics_user.create.CreateInternalPicsUserResponse;
import org.hkp.streams2.base.model.InternalPicsUser;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CreateInternalPicsUserMapper {

    CreateInternalPicsUserMapper INSTANCE = Mappers.getMapper( CreateInternalPicsUserMapper.class );

    InternalPicsUser dtoToModel(CreateInternalPicsUserRequest request);

    CreateInternalPicsUserResponse modelToResponse(InternalPicsUser model);
}