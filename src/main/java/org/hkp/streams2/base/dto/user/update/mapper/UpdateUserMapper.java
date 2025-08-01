package org.hkp.streams2.base.dto.user.update.mapper;

import org.hkp.streams2.base.dto.user.create.CreateCorporateUserRequest;
import org.hkp.streams2.base.dto.user.update.UpdateUserRequest;
import org.hkp.streams2.base.dto.user.update.UpdateUserResponse;
import org.hkp.streams2.base.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UpdateUserMapper {

    UpdateUserMapper INSTANCE = Mappers.getMapper( UpdateUserMapper.class );

    User dtoToModel(UpdateUserRequest request);

    UpdateUserResponse modelToResponse(User model);

    User requestToModel(CreateCorporateUserRequest model);
}