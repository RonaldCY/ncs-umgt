package org.hkp.streams2.base.service;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dto.sys_mail_recipient.create.CreateSysMailRecipientRequest;
import org.hkp.streams2.base.dto.sys_mail_recipient.create.CreateSysMailRecipientResponse;
import org.hkp.streams2.base.dto.sys_mail_recipient.create.mapper.CreateSysMailRecipientMapper;
import org.hkp.streams2.base.dto.sys_mail_recipient.search.SearchSysMailRecipientRequest;
import org.hkp.streams2.base.dto.sys_mail_recipient.search.SearchSysMailRecipientResponse;
import org.hkp.streams2.base.dto.sys_mail_recipient.search.mapper.SearchSysMailRecipientMapper;
import org.hkp.streams2.base.dto.sys_mail_recipient.update.UpdateSysMailRecipientRequest;
import org.hkp.streams2.base.dto.sys_mail_recipient.update.UpdateSysMailRecipientResponse;
import org.hkp.streams2.base.dto.sys_mail_recipient.update.mapper.UpdateSysMailRecipientMapper;
import org.hkp.streams2.base.dto.sys_mail_recipient.delete.DeleteSysMailRecipientRequest;
import org.hkp.streams2.base.dto.sys_mail_recipient.delete.DeleteSysMailRecipientResponse;
import org.hkp.streams2.base.dto.sys_mail_recipient.delete.mapper.DeleteSysMailRecipientMapper;
import org.hkp.streams2.base.model.SysMailRecipient;
import org.hkp.streams2.base.dao.sys_mail_recipient.SysMailRecipientDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.hkp.streams2.base.exception.SystemException;

import java.util.List;
import java.util.stream.Collectors;
import java.lang.Exception;

@Service
@Transactional(rollbackFor = Exception.class)
public class SysMailRecipientService {

    private final Logger logger = LogManager.getLogger(SysMailRecipientService.class);

    @Autowired
    private SysMailRecipientDao dao;

    public SearchSysMailRecipientResponse searchQuery(SearchSysMailRecipientRequest request){
        logger.info("search sysMailRecipient");

        val result = dao.findByCriteria(request.toMap());
        val count = dao.countByCriteria(request.toMap());

        val dtoList = result.stream().map(SearchSysMailRecipientMapper.INSTANCE::modelToResponse).collect(Collectors.toList());

        logger.info("Done search sysMailRecipient");
        return new SearchSysMailRecipientResponse(dtoList, count);
    }

    public CreateSysMailRecipientResponse createSysMailRecipient(CreateSysMailRecipientRequest request, String userId){
        logger.info("create sysMailRecipient");

        SysMailRecipient sysMailRecipient = CreateSysMailRecipientMapper.INSTANCE.dtoToModel(request);
        dao.insert(sysMailRecipient, userId);

        SysMailRecipient updated = dao.findById(sysMailRecipient.getId());

        logger.info("Done create sysMailRecipient");
        return CreateSysMailRecipientMapper.INSTANCE.modelToResponse(updated);
    }

    public UpdateSysMailRecipientResponse updateSysMailRecipient(UpdateSysMailRecipientRequest request, String userId) throws SystemException{
        logger.info("update sysMailRecipient");

        SysMailRecipient sysMailRecipient = UpdateSysMailRecipientMapper.INSTANCE.dtoToModel(request);
        dao.update(sysMailRecipient, userId);

        SysMailRecipient updated = dao.findById(request.getId());
        logger.info("Done update sysMailRecipient");

        return UpdateSysMailRecipientMapper.INSTANCE.modelToResponse(updated);
    }

    public DeleteSysMailRecipientResponse deleteSysMailRecipient(DeleteSysMailRecipientRequest request, String userId) {
        logger.info("delete sysMailRecipient");

        SysMailRecipient sysMailRecipient = DeleteSysMailRecipientMapper.INSTANCE.dtoToModel(request);
        dao.delete(sysMailRecipient, userId);

        logger.info("Done delete sysMailRecipient");
        return DeleteSysMailRecipientMapper.INSTANCE.modelToResponse(sysMailRecipient);
    }

}