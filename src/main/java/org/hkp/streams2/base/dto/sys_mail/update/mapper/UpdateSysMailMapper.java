package org.hkp.streams2.base.dto.sys_mail.update.mapper;

import org.hkp.streams2.base.dto.sys_mail.update.UpdateSysMailRequest;
import org.hkp.streams2.base.dto.sys_mail.update.UpdateSysMailResponse;
import org.hkp.streams2.base.model.SysMail;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UpdateSysMailMapper {

    UpdateSysMailMapper INSTANCE = Mappers.getMapper( UpdateSysMailMapper.class );

    SysMail dtoToModel(UpdateSysMailRequest request);

    UpdateSysMailResponse modelToResponse(SysMail model);
}