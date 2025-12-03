package org.hkp.streams2.base.service;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.constant.MailTypeEnum;
import org.hkp.streams2.base.dao.internal_no_pics_user.InternalNoPicsUserDao;
import org.hkp.streams2.base.dao.sys_mail_recipient.SysMailRecipientDao;
import org.hkp.streams2.base.dao.user.UserDao;
import org.hkp.streams2.base.dto.sys_mail.SysMailParam;
import org.hkp.streams2.base.dto.sys_mail.create.CreateSysMailRequest;
import org.hkp.streams2.base.dto.sys_mail.create.CreateSysMailResponse;
import org.hkp.streams2.base.dto.sys_mail.create.mapper.CreateSysMailMapper;
import org.hkp.streams2.base.dto.sys_mail.search.SearchSysMailRequest;
import org.hkp.streams2.base.dto.sys_mail.search.SearchSysMailResponse;
import org.hkp.streams2.base.dto.sys_mail.search.mapper.SearchSysMailMapper;
import org.hkp.streams2.base.dto.sys_mail.update.UpdateSysMailRequest;
import org.hkp.streams2.base.dto.sys_mail.update.UpdateSysMailResponse;
import org.hkp.streams2.base.dto.sys_mail.update.mapper.UpdateSysMailMapper;
import org.hkp.streams2.base.dto.sys_mail.delete.DeleteSysMailRequest;
import org.hkp.streams2.base.dto.sys_mail.delete.DeleteSysMailResponse;
import org.hkp.streams2.base.dto.sys_mail.delete.mapper.DeleteSysMailMapper;
import org.hkp.streams2.base.model.InternalNoPicsUser;
import org.hkp.streams2.base.model.SysMail;
import org.hkp.streams2.base.dao.sys_mail.SysMailDao;
import org.hkp.streams2.base.model.SysMailRecipient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.hkp.streams2.base.exception.SystemException;

import java.security.SecureRandom;
import java.util.List;
import java.util.stream.Collectors;
import java.lang.Exception;

@Service
@Transactional(rollbackFor = Exception.class)
public class SysMailService {

    private final Logger logger = LogManager.getLogger(SysMailService.class);

    @Autowired
    private SysMailDao dao;

    @Autowired
    private InternalNoPicsUserDao internalNoPicsUserDao;

    @Autowired
    private SysMailRecipientDao sysMailRecipientDao;

    @Autowired
    private UserDao userDao;

    public SearchSysMailResponse searchQuery(SearchSysMailRequest request){
        logger.info("search sysMail");

        val result = dao.findByCriteria(request.toMap());
        val count = dao.countByCriteria(request.toMap());

        val dtoList = result.stream().map(SearchSysMailMapper.INSTANCE::modelToResponse).collect(Collectors.toList());

        logger.info("Done search sysMail");
        return new SearchSysMailResponse(dtoList, count);
    }

    public CreateSysMailResponse createSysMail(CreateSysMailRequest request, String userId){
        logger.info("create sysMail");

        SysMail sysMail = CreateSysMailMapper.INSTANCE.dtoToModel(request);
        dao.insert(sysMail, userId);

        SysMail updated = dao.findById(sysMail.getId());

        logger.info("Done create sysMail");
        return CreateSysMailMapper.INSTANCE.modelToResponse(updated);
    }

    public UpdateSysMailResponse updateSysMail(UpdateSysMailRequest request, String userId) throws SystemException{
        logger.info("update sysMail");

        SysMail sysMail = UpdateSysMailMapper.INSTANCE.dtoToModel(request);
        dao.update(sysMail, userId);

        SysMail updated = dao.findById(request.getId());
        logger.info("Done update sysMail");

        return UpdateSysMailMapper.INSTANCE.modelToResponse(updated);
    }

    public DeleteSysMailResponse deleteSysMail(DeleteSysMailRequest request, String userId) {
        logger.info("delete sysMail");

        SysMail sysMail = DeleteSysMailMapper.INSTANCE.dtoToModel(request);
        dao.delete(sysMail, userId);

        logger.info("Done delete sysMail");
        return DeleteSysMailMapper.INSTANCE.modelToResponse(sysMail);
    }

    private String generateOneTimePassword(){
        SecureRandom rnd = new SecureRandom();
        int number = rnd.nextInt(999999);

        // this will convert any number sequence into 6 character.
        return String.format("%06d", number);
    }

    public void sendOtpForInternalNonPics(Long internalNoPicsUserId, String email){

        val otp = generateOneTimePassword();

        val param = new SysMailParam(
                "One Time Password from STREAMS2",
                "You are logging from STREAMS2, your one time password is:<br/>" +
                        "<br/>" +
                        otp +
                        "<br/>" +
                        "This is a system-generated email. Please do not reply to this email.<br/>",
                MailTypeEnum.SMTP,
                email
                );

        internalNoPicsUserDao.updateOtp(internalNoPicsUserId, otp);

        sendMail(param, internalNoPicsUserId);
    }

    public void sendOtpForExternal(Long userId, String email){

        val otp = generateOneTimePassword();

        val param = new SysMailParam(
                "One Time Password from STREAMS2",
                "You are logging from STREAMS2, your one time password is:<br/>" +
                        "<br/>" +
                        otp +
                        "<br/>" +
                        "<br/>" +
                        "This is a system-generated email. Please do not reply to this email.<br/>",
                MailTypeEnum.SMTP,
                email
        );

        userDao.updateOtp(userId, otp);

        sendMail(param, userId);
    }

    private void sendMail(SysMailParam param, Long internalNoPicsUserId){

        val sysMail = new SysMail();
        sysMail.setContent(param.getContent());
        sysMail.setEmailMode(param.getMailType().getValue());
        sysMail.setEmailSubject(param.getSubject());
        sysMail.setStatus("P");
        dao.insert(sysMail, String.valueOf(internalNoPicsUserId));

        val recipientList = param.getTo().stream().map((to) -> {
            val recipient = new SysMailRecipient();
            recipient.setSysMailId(sysMail.getId());
            recipient.setType("TO");
            recipient.setEmailAddr(to);
            return recipient;
        }).collect(Collectors.toList());

        sysMailRecipientDao.batchInsert(recipientList, String.valueOf(internalNoPicsUserId));
    }

}