package org.hkp.streams2.base.dto.streams2_org.delete.mapper;

import org.hkp.streams2.base.dto.streams2_org.delete.DeleteStreams2OrgRequest;
import org.hkp.streams2.base.dto.streams2_org.delete.DeleteStreams2OrgResponse;
import org.hkp.streams2.base.model.Streams2Org;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DeleteStreams2OrgMapper {

    DeleteStreams2OrgMapper INSTANCE = Mappers.getMapper( DeleteStreams2OrgMapper.class );

    Streams2Org dtoToModel(DeleteStreams2OrgRequest request);

    DeleteStreams2OrgResponse modelToResponse(Streams2Org model);
}