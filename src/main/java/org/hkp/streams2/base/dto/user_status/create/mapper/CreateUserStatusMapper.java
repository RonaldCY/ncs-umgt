package org.hkp.streams2.base.dto.user_status.create.mapper;

import org.hkp.streams2.base.dto.user_status.create.CreateUserStatusRequest;
import org.hkp.streams2.base.dto.user_status.create.CreateUserStatusResponse;
import org.hkp.streams2.base.model.UserStatus;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CreateUserStatusMapper {

    CreateUserStatusMapper INSTANCE = Mappers.getMapper( CreateUserStatusMapper.class );

    UserStatus dtoToModel(CreateUserStatusRequest request);

    CreateUserStatusResponse modelToResponse(UserStatus model);
}