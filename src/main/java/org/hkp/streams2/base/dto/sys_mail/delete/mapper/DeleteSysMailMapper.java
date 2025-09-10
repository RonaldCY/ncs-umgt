package org.hkp.streams2.base.dto.sys_mail.delete.mapper;

import org.hkp.streams2.base.dto.sys_mail.delete.DeleteSysMailRequest;
import org.hkp.streams2.base.dto.sys_mail.delete.DeleteSysMailResponse;
import org.hkp.streams2.base.model.SysMail;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DeleteSysMailMapper {

    DeleteSysMailMapper INSTANCE = Mappers.getMapper( DeleteSysMailMapper.class );

    SysMail dtoToModel(DeleteSysMailRequest request);

    DeleteSysMailResponse modelToResponse(SysMail model);
}