package org.hkp.streams2.base.dto.transaction_img_data.update.mapper;

import org.hkp.streams2.base.dto.transaction_img_data.update.UpdateTransactionImgDataRequest;
import org.hkp.streams2.base.dto.transaction_img_data.update.UpdateTransactionImgDataResponse;
import org.hkp.streams2.base.model.TransactionImgData;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UpdateTransactionImgDataMapper {

    UpdateTransactionImgDataMapper INSTANCE = Mappers.getMapper( UpdateTransactionImgDataMapper.class );

    TransactionImgData dtoToModel(UpdateTransactionImgDataRequest request);

    UpdateTransactionImgDataResponse modelToResponse(TransactionImgData model);
}