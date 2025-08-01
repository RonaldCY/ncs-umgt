package org.hkp.streams2.base.dto.streams2_org.update.mapper;

import org.hkp.streams2.base.dto.streams2_org.update.UpdateStreams2OrgRequest;
import org.hkp.streams2.base.dto.streams2_org.update.UpdateStreams2OrgResponse;
import org.hkp.streams2.base.model.Streams2Org;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UpdateStreams2OrgMapper {

    UpdateStreams2OrgMapper INSTANCE = Mappers.getMapper( UpdateStreams2OrgMapper.class );

    Streams2Org dtoToModel(UpdateStreams2OrgRequest request);

    UpdateStreams2OrgResponse modelToResponse(Streams2Org model);
}