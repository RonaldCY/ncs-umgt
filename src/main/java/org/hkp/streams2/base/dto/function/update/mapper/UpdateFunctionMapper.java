package org.hkp.streams2.base.dto.function.update.mapper;

import org.hkp.streams2.base.dto.function.update.UpdateFunctionRequest;
import org.hkp.streams2.base.dto.function.update.UpdateFunctionResponse;
import org.hkp.streams2.base.model.Function;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UpdateFunctionMapper {

    UpdateFunctionMapper INSTANCE = Mappers.getMapper( UpdateFunctionMapper.class );

    Function dtoToModel(UpdateFunctionRequest request);

    UpdateFunctionResponse modelToResponse(Function model);
}