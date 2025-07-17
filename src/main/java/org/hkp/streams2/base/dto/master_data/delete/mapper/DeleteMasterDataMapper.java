package org.hkp.streams2.base.dto.master_data.delete.mapper;

import org.hkp.streams2.base.dto.master_data.delete.DeleteMasterDataRequest;
import org.hkp.streams2.base.dto.master_data.delete.DeleteMasterDataResponse;
import org.hkp.streams2.base.model.MasterData;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DeleteMasterDataMapper {

    DeleteMasterDataMapper INSTANCE = Mappers.getMapper( DeleteMasterDataMapper.class );

    MasterData dtoToModel(DeleteMasterDataRequest request);

    DeleteMasterDataResponse modelToResponse(MasterData model);
}