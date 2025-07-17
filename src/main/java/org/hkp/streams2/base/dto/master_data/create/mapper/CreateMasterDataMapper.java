package org.hkp.streams2.base.dto.master_data.create.mapper;

import org.hkp.streams2.base.dto.master_data.create.CreateMasterDataRequest;
import org.hkp.streams2.base.dto.master_data.create.CreateMasterDataResponse;
import org.hkp.streams2.base.model.MasterData;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CreateMasterDataMapper {

    CreateMasterDataMapper INSTANCE = Mappers.getMapper( CreateMasterDataMapper.class );

    MasterData dtoToModel(CreateMasterDataRequest request);

    CreateMasterDataResponse modelToResponse(MasterData model);
}