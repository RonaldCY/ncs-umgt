package org.hkp.streams2.base.dto.function.delete.mapper;

import org.hkp.streams2.base.dto.function.delete.DeleteFunctionRequest;
import org.hkp.streams2.base.dto.function.delete.DeleteFunctionResponse;
import org.hkp.streams2.base.model.Function;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DeleteFunctionMapper {

    DeleteFunctionMapper INSTANCE = Mappers.getMapper( DeleteFunctionMapper.class );

    Function dtoToModel(DeleteFunctionRequest request);

    DeleteFunctionResponse modelToResponse(Function model);
}