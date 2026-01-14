package org.hkp.streams2.base.dto.transaction_log.create.mapper;

import org.hkp.streams2.base.dto.transaction_log.create.CreateTransactionLogRequest;
import org.hkp.streams2.base.dto.transaction_log.create.CreateTransactionLogResponse;
import org.hkp.streams2.base.model.TransactionLog;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CreateTransactionLogMapper {

    CreateTransactionLogMapper INSTANCE = Mappers.getMapper( CreateTransactionLogMapper.class );

    TransactionLog dtoToModel(CreateTransactionLogRequest request);

    CreateTransactionLogResponse modelToResponse(TransactionLog model);
}