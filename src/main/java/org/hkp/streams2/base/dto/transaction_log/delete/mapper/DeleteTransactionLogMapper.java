package org.hkp.streams2.base.dto.transaction_log.delete.mapper;

import org.hkp.streams2.base.dto.transaction_log.delete.DeleteTransactionLogRequest;
import org.hkp.streams2.base.dto.transaction_log.delete.DeleteTransactionLogResponse;
import org.hkp.streams2.base.model.TransactionLog;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DeleteTransactionLogMapper {

    DeleteTransactionLogMapper INSTANCE = Mappers.getMapper( DeleteTransactionLogMapper.class );

    TransactionLog dtoToModel(DeleteTransactionLogRequest request);

    DeleteTransactionLogResponse modelToResponse(TransactionLog model);
}