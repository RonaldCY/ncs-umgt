package org.hkp.streams2.base.dto.function.create.mapper;

import org.hkp.streams2.base.dto.function.create.CreateFunctionRequest;
import org.hkp.streams2.base.dto.function.create.CreateFunctionResponse;
import org.hkp.streams2.base.model.Function;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CreateFunctionMapper {

    CreateFunctionMapper INSTANCE = Mappers.getMapper( CreateFunctionMapper.class );

    Function dtoToModel(CreateFunctionRequest request);

    CreateFunctionResponse modelToResponse(Function model);
}