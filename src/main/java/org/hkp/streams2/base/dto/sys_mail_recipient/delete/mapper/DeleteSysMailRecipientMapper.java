package org.hkp.streams2.base.dto.sys_mail_recipient.delete.mapper;

import org.hkp.streams2.base.dto.sys_mail_recipient.delete.DeleteSysMailRecipientRequest;
import org.hkp.streams2.base.dto.sys_mail_recipient.delete.DeleteSysMailRecipientResponse;
import org.hkp.streams2.base.model.SysMailRecipient;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DeleteSysMailRecipientMapper {

    DeleteSysMailRecipientMapper INSTANCE = Mappers.getMapper( DeleteSysMailRecipientMapper.class );

    SysMailRecipient dtoToModel(DeleteSysMailRecipientRequest request);

    DeleteSysMailRecipientResponse modelToResponse(SysMailRecipient model);
}