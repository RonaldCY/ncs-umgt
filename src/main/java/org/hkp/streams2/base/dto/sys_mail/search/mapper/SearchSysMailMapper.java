package org.hkp.streams2.base.dto.sys_mail.search.mapper;

import org.hkp.streams2.base.dto.sys_mail.search.SearchSysMailDTO;
import org.hkp.streams2.base.model.SysMail;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SearchSysMailMapper {

    SearchSysMailMapper INSTANCE = Mappers.getMapper( SearchSysMailMapper.class );

    SearchSysMailDTO modelToResponse(SysMail model);
}