package org.hkp.streams2.base.dto.sys_mail.create.mapper;

import org.hkp.streams2.base.dto.sys_mail.create.CreateSysMailRequest;
import org.hkp.streams2.base.dto.sys_mail.create.CreateSysMailResponse;
import org.hkp.streams2.base.model.SysMail;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CreateSysMailMapper {

    CreateSysMailMapper INSTANCE = Mappers.getMapper( CreateSysMailMapper.class );

    SysMail dtoToModel(CreateSysMailRequest request);

    CreateSysMailResponse modelToResponse(SysMail model);
}