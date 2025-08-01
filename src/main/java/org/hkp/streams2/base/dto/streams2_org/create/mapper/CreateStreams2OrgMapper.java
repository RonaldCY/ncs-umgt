package org.hkp.streams2.base.dto.streams2_org.create.mapper;

import org.hkp.streams2.base.dto.streams2_org.create.CreateStreams2OrgRequest;
import org.hkp.streams2.base.dto.streams2_org.create.CreateStreams2OrgResponse;
import org.hkp.streams2.base.model.Streams2Org;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CreateStreams2OrgMapper {

    CreateStreams2OrgMapper INSTANCE = Mappers.getMapper( CreateStreams2OrgMapper.class );

    Streams2Org dtoToModel(CreateStreams2OrgRequest request);

    CreateStreams2OrgResponse modelToResponse(Streams2Org model);
}