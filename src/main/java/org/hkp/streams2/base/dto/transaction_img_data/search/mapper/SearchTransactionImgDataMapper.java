package org.hkp.streams2.base.dto.transaction_img_data.search.mapper;

import org.hkp.streams2.base.dto.transaction_img_data.search.SearchTransactionImgDataDTO;
import org.hkp.streams2.base.model.TransactionImgData;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SearchTransactionImgDataMapper {

    SearchTransactionImgDataMapper INSTANCE = Mappers.getMapper( SearchTransactionImgDataMapper.class );

    SearchTransactionImgDataDTO modelToResponse(TransactionImgData model);
}