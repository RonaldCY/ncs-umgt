package org.hkp.streams2.base.dto.user_status.delete.mapper;

import org.hkp.streams2.base.dto.user_status.delete.DeleteUserStatusRequest;
import org.hkp.streams2.base.dto.user_status.delete.DeleteUserStatusResponse;
import org.hkp.streams2.base.model.UserStatus;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DeleteUserStatusMapper {

    DeleteUserStatusMapper INSTANCE = Mappers.getMapper( DeleteUserStatusMapper.class );

    UserStatus dtoToModel(DeleteUserStatusRequest request);

    DeleteUserStatusResponse modelToResponse(UserStatus model);
}