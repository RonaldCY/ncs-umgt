package org.hkp.streams2.base.dto.master_data.search.mapper;

import org.hkp.streams2.base.dto.master_data.search.SearchMasterDataDTO;
import org.hkp.streams2.base.model.MasterData;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SearchMasterDataMapper {

    SearchMasterDataMapper INSTANCE = Mappers.getMapper( SearchMasterDataMapper.class );

    SearchMasterDataDTO modelToResponse(MasterData model);
}