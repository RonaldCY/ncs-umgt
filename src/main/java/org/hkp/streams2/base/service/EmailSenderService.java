package org.hkp.streams2.base.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.feign.SystemConfigurationClient;
import org.hkp.streams2.base.util.DateTimeUtil;
import org.hkp.streams2.base.util.MailClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service(value = "emailSenderService")
public class EmailSenderService {

    @Value("${spring.mail.username.errorHandlingTo}")
    private String toErrorHandling;
    private Logger logger = LogManager.getLogger(EmailSenderService.class);
    @Autowired
    private MailClient mailClient;

    @Autowired
    private SystemConfigurationClient systemConfigurationClient;

    public void sendErrorMessageToAdmin(String errorMsg, Boolean isErrorHandling) {
        String email = toErrorHandling;
//        ConfigTableData emailConfigTableData = systemConfigurationClient.getConfigTableDataByKeyAndType(Constant.SYSTEM_ERROR_HANDLING_SEND_EMAIL_TO_ADDRESS,
//                Constant.SYSTEM_ERROR_HANDLING);
//        String email = emailConfigTableData.getConfigValue();
        logger.debug("system error occurred, sent email to: " + email);

        // send email
        String subject = "Error Message from FINEST System";
        StringBuffer content = new StringBuffer();
        content.append("A system error occurred in internal orchestration service from FINEST System,");
        content.append("<br /><br />");
        content.append("The error occurred on: " + DateTimeUtil.formatterDateTime(new Date()));
        content.append("<br /><br />");
        content.append("The error information: ");
        content.append("<br />");
        content.append(errorMsg);
        content.append("<br /><br />");
        content.append("This is a system-generated email. Please do not reply to this email.");
        content.append("<br /><br />");

        try {
            mailClient.sendMail(new String[] {email}, null, subject, content.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
