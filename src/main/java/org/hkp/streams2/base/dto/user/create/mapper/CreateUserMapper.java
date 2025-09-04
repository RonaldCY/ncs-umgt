package org.hkp.streams2.base.dto.user.create.mapper;

import org.hkp.streams2.base.dto.internal_pics_user.create.CreateUserProfile;
import org.hkp.streams2.base.dto.user.create.CreateCorporateUserRequest;
import org.hkp.streams2.base.dto.user.create.CreateUserRequest;
import org.hkp.streams2.base.dto.user.create.CreateUserResponse;
import org.hkp.streams2.base.model.InternalPicsUser;
import org.hkp.streams2.base.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CreateUserMapper {

    CreateUserMapper INSTANCE = Mappers.getMapper( CreateUserMapper.class );

    User dtoToModel(CreateUserRequest request);

    CreateUserResponse modelToResponse(User model);

    InternalPicsUser modelToResponse(CreateUserProfile model);

    CreateUserRequest requestToModel(CreateCorporateUserRequest request);
}