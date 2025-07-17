package org.hkp.streams2.base.dto.password_history.delete.mapper;

import org.hkp.streams2.base.dto.password_history.delete.DeletePasswordHistoryRequest;
import org.hkp.streams2.base.dto.password_history.delete.DeletePasswordHistoryResponse;
import org.hkp.streams2.base.model.PasswordHistory;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DeletePasswordHistoryMapper {

    DeletePasswordHistoryMapper INSTANCE = Mappers.getMapper( DeletePasswordHistoryMapper.class );

    PasswordHistory dtoToModel(DeletePasswordHistoryRequest request);

    DeletePasswordHistoryResponse modelToResponse(PasswordHistory model);
}