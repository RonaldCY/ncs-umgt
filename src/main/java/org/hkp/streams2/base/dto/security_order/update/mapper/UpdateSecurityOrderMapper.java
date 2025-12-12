package org.hkp.streams2.base.dto.security_order.update.mapper;

import org.hkp.streams2.base.dto.security_order.update.UpdateSecurityOrderRequest;
import org.hkp.streams2.base.dto.security_order.update.UpdateSecurityOrderResponse;
import org.hkp.streams2.base.model.SecurityOrder;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UpdateSecurityOrderMapper {

    UpdateSecurityOrderMapper INSTANCE = Mappers.getMapper( UpdateSecurityOrderMapper.class );

    SecurityOrder dtoToModel(UpdateSecurityOrderRequest request);

    UpdateSecurityOrderResponse modelToResponse(SecurityOrder model);
}