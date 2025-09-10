package org.hkp.streams2.base.dto.sys_mail_recipient.create.mapper;

import org.hkp.streams2.base.dto.sys_mail_recipient.create.CreateSysMailRecipientRequest;
import org.hkp.streams2.base.dto.sys_mail_recipient.create.CreateSysMailRecipientResponse;
import org.hkp.streams2.base.model.SysMailRecipient;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CreateSysMailRecipientMapper {

    CreateSysMailRecipientMapper INSTANCE = Mappers.getMapper( CreateSysMailRecipientMapper.class );

    SysMailRecipient dtoToModel(CreateSysMailRecipientRequest request);

    CreateSysMailRecipientResponse modelToResponse(SysMailRecipient model);
}