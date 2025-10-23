package org.hkp.streams2.base.service;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.hkp.streams2.base.response.ResponseWrapper;
import org.hkp.streams2.base.util.GimpyFactoryExtends;
import org.hkp.streams2.base.util.Streams2Captcha;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Date;

@Service
@Transactional
public class LoginCaptchaService {

    @Value("#{new Boolean('${cookie.secure}')}")
    private Boolean cookieSecure;
    private final Logger logger = LoggerFactory.getLogger(LoginCaptchaService.class);
    //private static ImageCaptchaService instance = new DefaultManageableImageCaptchaService();
    private final GimpyFactoryExtends gimpyFactory = new GimpyFactoryExtends();
    //private static ImageCaptchaService instance = new DefaultManageableImageCaptchaService();

    public ResponseEntity<ResponseWrapper> getCaptchaImage(HttpServletRequest httpServletRequest, String captchaWord) {

        try {
            Streams2Captcha captcha = gimpyFactory.getImageCaptchaNew(httpServletRequest.getLocale(), captchaWord);
            BufferedImage challenge = captcha.getImageChallenge();

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(challenge, "jpg", baos);
            byte[] bytes = baos.toByteArray();

            return ResponseEntity.ok(new ResponseWrapper("Get data successful", bytes));
        } catch (IllegalArgumentException e) {
            logger.debug(e.toString());
            return ResponseEntity.status(500).body(new ResponseWrapper(e.toString()));
        } catch (IOException e) {
            logger.debug(e.toString());
            throw new RuntimeException(e);
        }
    }

//    public ResponseEntity<ResponseWrapper> validateCaptcha(ValidateCaptchaRequest request, String userName, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) {
//
//
//        Boolean isResponseCorrect = Boolean.FALSE;
//        String response = request.getInputCaptcha();
//        User user = userMapper.findUserByName(userName);
//        String answer = userMapper.getCaptchaWord(user.getId());
//
//        try {
//            logger.debug("xxxxxxxxxxxxxxxxxxx");
//            isResponseCorrect = response.equals(answer);
//        } catch (IllegalArgumentException e) {
//            //should not happen, may be thrown if the id is not valid
//        }
//        //do something according to the result!
//        if(isResponseCorrect){
//            insertAuditLogForCaptcha(user,true, answer, response);
//            return ResponseEntity.ok(new ResponseWrapper(true, 200, "validate success", null));
//        }
//        else{
//            insertAuditLogForCaptcha(user,false, answer, response);
//            return ResponseEntity.status(530).body(new ResponseWrapper(false, 530, "Input invalid, please try again."));
//        }
//
//    }

//    public void insertAuditLogForCaptcha(User user, boolean isVerifySuccess, String answer, String submit_captcha){
//        String actionDesc = isVerifySuccess ? Constant.AUDIT_ACTION_DESCRIPTION_CAPTCHA_VERIFY_SUCCESSFULLY : Constant.AUDIT_ACTION_DESCRIPTION_CAPTCHA_VERIFY_FAILED;
//        String logDetails = isVerifySuccess ? Constant.AUDIT_LOG_DETAIL_CAPTCHA_VERIFY_SUCCESSFULLY : Constant.AUDIT_LOG_DETAIL_CAPTCHA_VERIFY_FAILED;
//        if(!isVerifySuccess){
//            logDetails = logDetails + " (captcha word: " + answer + ", user input: " + submit_captcha + ")";
//        }
//        else{
//            logDetails = logDetails + " (captcha word: " + answer + ")";
//        }
//
//        auditLogMapper.insertAuditLog(new AuditLog(new Date(), String.valueOf(user.getId()), user.getStaffName(),
//                Constant.AUDIT_TYPE_DESCRIPTION_ADM, actionDesc, "", logDetails));
//
//    }

}