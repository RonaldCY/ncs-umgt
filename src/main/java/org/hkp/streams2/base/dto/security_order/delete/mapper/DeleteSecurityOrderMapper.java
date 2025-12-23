package org.hkp.streams2.base.dto.security_order.delete.mapper;

import org.hkp.streams2.base.dto.security_order.delete.DeleteSecurityOrderRequest;
import org.hkp.streams2.base.dto.security_order.delete.DeleteSecurityOrderResponse;
import org.hkp.streams2.base.model.SecurityOrder;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DeleteSecurityOrderMapper {

    DeleteSecurityOrderMapper INSTANCE = Mappers.getMapper( DeleteSecurityOrderMapper.class );

    SecurityOrder dtoToModel(DeleteSecurityOrderRequest request);

    DeleteSecurityOrderResponse modelToResponse(SecurityOrder model);
}