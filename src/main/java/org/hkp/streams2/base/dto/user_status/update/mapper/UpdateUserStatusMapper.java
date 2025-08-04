package org.hkp.streams2.base.dto.user_status.update.mapper;

import org.hkp.streams2.base.dto.user_status.update.UpdateUserStatusRequest;
import org.hkp.streams2.base.dto.user_status.update.UpdateUserStatusResponse;
import org.hkp.streams2.base.model.UserStatus;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UpdateUserStatusMapper {

    UpdateUserStatusMapper INSTANCE = Mappers.getMapper( UpdateUserStatusMapper.class );

    UserStatus dtoToModel(UpdateUserStatusRequest request);

    UpdateUserStatusResponse modelToResponse(UserStatus model);
}