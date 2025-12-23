package org.hkp.streams2.base.dto.security_order.create.mapper;

import org.hkp.streams2.base.dto.security_order.create.CreateSecurityOrderRequest;
import org.hkp.streams2.base.dto.security_order.create.CreateSecurityOrderResponse;
import org.hkp.streams2.base.model.SecurityOrder;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CreateSecurityOrderMapper {

    CreateSecurityOrderMapper INSTANCE = Mappers.getMapper( CreateSecurityOrderMapper.class );

    SecurityOrder dtoToModel(CreateSecurityOrderRequest request);

    CreateSecurityOrderResponse modelToResponse(SecurityOrder model);
}