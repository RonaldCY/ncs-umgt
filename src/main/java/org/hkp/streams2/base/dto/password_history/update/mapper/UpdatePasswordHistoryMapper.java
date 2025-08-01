package org.hkp.streams2.base.dto.password_history.update.mapper;

import org.hkp.streams2.base.dto.password_history.update.UpdatePasswordHistoryRequest;
import org.hkp.streams2.base.dto.password_history.update.UpdatePasswordHistoryResponse;
import org.hkp.streams2.base.model.PasswordHistory;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UpdatePasswordHistoryMapper {

    UpdatePasswordHistoryMapper INSTANCE = Mappers.getMapper( UpdatePasswordHistoryMapper.class );

    PasswordHistory dtoToModel(UpdatePasswordHistoryRequest request);

    UpdatePasswordHistoryResponse modelToResponse(PasswordHistory model);
}