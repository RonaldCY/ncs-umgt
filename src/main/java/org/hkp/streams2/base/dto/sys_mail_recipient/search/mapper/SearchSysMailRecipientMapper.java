package org.hkp.streams2.base.dto.sys_mail_recipient.search.mapper;

import org.hkp.streams2.base.dto.sys_mail_recipient.search.SearchSysMailRecipientDTO;
import org.hkp.streams2.base.model.SysMailRecipient;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SearchSysMailRecipientMapper {

    SearchSysMailRecipientMapper INSTANCE = Mappers.getMapper( SearchSysMailRecipientMapper.class );

    SearchSysMailRecipientDTO modelToResponse(SysMailRecipient model);
}