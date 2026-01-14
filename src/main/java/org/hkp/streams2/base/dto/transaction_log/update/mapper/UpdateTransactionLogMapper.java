package org.hkp.streams2.base.dto.transaction_log.update.mapper;

import org.hkp.streams2.base.dto.transaction_log.update.UpdateTransactionLogRequest;
import org.hkp.streams2.base.dto.transaction_log.update.UpdateTransactionLogResponse;
import org.hkp.streams2.base.model.TransactionLog;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UpdateTransactionLogMapper {

    UpdateTransactionLogMapper INSTANCE = Mappers.getMapper( UpdateTransactionLogMapper.class );

    TransactionLog dtoToModel(UpdateTransactionLogRequest request);

    UpdateTransactionLogResponse modelToResponse(TransactionLog model);
}