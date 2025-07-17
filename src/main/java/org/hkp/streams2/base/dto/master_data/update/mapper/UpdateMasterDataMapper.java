package org.hkp.streams2.base.dto.master_data.update.mapper;

import org.hkp.streams2.base.dto.master_data.update.UpdateMasterDataRequest;
import org.hkp.streams2.base.dto.master_data.update.UpdateMasterDataResponse;
import org.hkp.streams2.base.model.MasterData;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UpdateMasterDataMapper {

    UpdateMasterDataMapper INSTANCE = Mappers.getMapper( UpdateMasterDataMapper.class );

    MasterData dtoToModel(UpdateMasterDataRequest request);

    UpdateMasterDataResponse modelToResponse(MasterData model);
}