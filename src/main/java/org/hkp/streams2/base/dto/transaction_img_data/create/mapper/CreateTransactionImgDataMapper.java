package org.hkp.streams2.base.dto.transaction_img_data.create.mapper;

import org.hkp.streams2.base.dto.transaction_img_data.create.CreateTransactionImgDataRequest;
import org.hkp.streams2.base.dto.transaction_img_data.create.CreateTransactionImgDataResponse;
import org.hkp.streams2.base.model.TransactionImgData;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CreateTransactionImgDataMapper {

    CreateTransactionImgDataMapper INSTANCE = Mappers.getMapper( CreateTransactionImgDataMapper.class );

    TransactionImgData dtoToModel(CreateTransactionImgDataRequest request);

    CreateTransactionImgDataResponse modelToResponse(TransactionImgData model);
}