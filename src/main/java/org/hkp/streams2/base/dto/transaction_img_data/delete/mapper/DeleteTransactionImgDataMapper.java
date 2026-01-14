package org.hkp.streams2.base.dto.transaction_img_data.delete.mapper;

import org.hkp.streams2.base.dto.transaction_img_data.delete.DeleteTransactionImgDataRequest;
import org.hkp.streams2.base.dto.transaction_img_data.delete.DeleteTransactionImgDataResponse;
import org.hkp.streams2.base.model.TransactionImgData;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DeleteTransactionImgDataMapper {

    DeleteTransactionImgDataMapper INSTANCE = Mappers.getMapper( DeleteTransactionImgDataMapper.class );

    TransactionImgData dtoToModel(DeleteTransactionImgDataRequest request);

    DeleteTransactionImgDataResponse modelToResponse(TransactionImgData model);
}