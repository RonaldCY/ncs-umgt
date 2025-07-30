package org.hkp.streams2.base.dto.streams2_org.search.mapper;

import org.hkp.streams2.base.dto.streams2_org.search.SearchStreams2OrgDTO;
import org.hkp.streams2.base.model.Streams2Org;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SearchStreams2OrgMapper {

    SearchStreams2OrgMapper INSTANCE = Mappers.getMapper( SearchStreams2OrgMapper.class );

    SearchStreams2OrgDTO modelToResponse(Streams2Org model);
}