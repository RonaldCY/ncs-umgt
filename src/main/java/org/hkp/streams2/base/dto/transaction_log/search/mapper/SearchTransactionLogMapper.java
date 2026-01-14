package org.hkp.streams2.base.dto.transaction_log.search.mapper;

import org.hkp.streams2.base.dto.transaction_log.search.SearchTransactionLogDTO;
import org.hkp.streams2.base.model.TransactionLog;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SearchTransactionLogMapper {

    SearchTransactionLogMapper INSTANCE = Mappers.getMapper( SearchTransactionLogMapper.class );

    SearchTransactionLogDTO modelToResponse(TransactionLog model);
}