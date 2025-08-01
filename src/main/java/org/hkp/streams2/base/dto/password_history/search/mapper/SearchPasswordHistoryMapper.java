package org.hkp.streams2.base.dto.password_history.search.mapper;

import org.hkp.streams2.base.dto.password_history.search.SearchPasswordHistoryDTO;
import org.hkp.streams2.base.model.PasswordHistory;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SearchPasswordHistoryMapper {

    SearchPasswordHistoryMapper INSTANCE = Mappers.getMapper( SearchPasswordHistoryMapper.class );

    SearchPasswordHistoryDTO modelToResponse(PasswordHistory model);
}