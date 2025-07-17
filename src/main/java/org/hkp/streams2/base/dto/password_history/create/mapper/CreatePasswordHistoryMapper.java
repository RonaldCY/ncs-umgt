package org.hkp.streams2.base.dto.password_history.create.mapper;

import org.hkp.streams2.base.dto.password_history.create.CreatePasswordHistoryRequest;
import org.hkp.streams2.base.dto.password_history.create.CreatePasswordHistoryResponse;
import org.hkp.streams2.base.model.PasswordHistory;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CreatePasswordHistoryMapper {

    CreatePasswordHistoryMapper INSTANCE = Mappers.getMapper( CreatePasswordHistoryMapper.class );

    PasswordHistory dtoToModel(CreatePasswordHistoryRequest request);

    CreatePasswordHistoryResponse modelToResponse(PasswordHistory model);
}