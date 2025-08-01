package org.hkp.streams2.base.dto.user.delete.mapper;

import org.hkp.streams2.base.dto.user.delete.DeleteUserRequest;
import org.hkp.streams2.base.dto.user.delete.DeleteUserResponse;
import org.hkp.streams2.base.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DeleteUserMapper {

    DeleteUserMapper INSTANCE = Mappers.getMapper( DeleteUserMapper.class );

    User dtoToModel(DeleteUserRequest request);

    DeleteUserResponse modelToResponse(User model);
}