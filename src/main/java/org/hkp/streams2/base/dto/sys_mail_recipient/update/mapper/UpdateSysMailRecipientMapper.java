package org.hkp.streams2.base.dto.sys_mail_recipient.update.mapper;

import org.hkp.streams2.base.dto.sys_mail_recipient.update.UpdateSysMailRecipientRequest;
import org.hkp.streams2.base.dto.sys_mail_recipient.update.UpdateSysMailRecipientResponse;
import org.hkp.streams2.base.model.SysMailRecipient;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UpdateSysMailRecipientMapper {

    UpdateSysMailRecipientMapper INSTANCE = Mappers.getMapper( UpdateSysMailRecipientMapper.class );

    SysMailRecipient dtoToModel(UpdateSysMailRecipientRequest request);

    UpdateSysMailRecipientResponse modelToResponse(SysMailRecipient model);
}