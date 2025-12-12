package org.hkp.streams2.base.dto.security_order.search.mapper;

import org.hkp.streams2.base.dto.security_order.search.SearchSecurityOrderDTO;
import org.hkp.streams2.base.model.SecurityOrder;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SearchSecurityOrderMapper {

    SearchSecurityOrderMapper INSTANCE = Mappers.getMapper( SearchSecurityOrderMapper.class );

    SearchSecurityOrderDTO modelToResponse(SecurityOrder model);
}