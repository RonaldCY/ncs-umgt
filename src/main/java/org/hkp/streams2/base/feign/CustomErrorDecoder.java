package org.hkp.streams2.base.feign;

import com.fasterxml.jackson.databind.ObjectMapper;
import feign.Response;
import feign.codec.ErrorDecoder;
import lombok.val;
import org.apache.commons.codec.Charsets;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.hkp.streams2.base.service.EmailSenderService;
import org.hkp.streams2.base.util.SpringUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CustomErrorDecoder implements ErrorDecoder {

    private final Logger logger = LoggerFactory.getLogger(CustomErrorDecoder.class);

    @Override
    public Exception decode(String methodKey, Response response) {
        String requestUrl = response.request().url();
        Response.Body responseBody = response.body();

        val error = new FeignException();
        error.setErrorStatusCode(response.status());
        try {
            logger.debug("001");
            val mapper = new ObjectMapper();
            val json = IOUtils.toString(response.body().asInputStream(), Charsets.UTF_8);
            try{
                logger.debug("002");
                val errorObj = mapper.readValue(json, Object.class);
                error.setErrorObj(errorObj);

                String errorCode = String.valueOf(error.getErrorStatusCode());
                if (!StringUtils.isBlank(errorCode) && !errorCode.equals("530") && errorCode.startsWith("5")){
                    logger.debug("A error email will send to Admin");
                    EmailSenderService emailSenderService = (EmailSenderService) SpringUtil.getBean("emailSenderService");
                    emailSenderService.sendErrorMessageToAdmin(json, Boolean.TRUE);
                }
            }
            catch(Exception e){
                logger.debug("003");
                error.setErrorObj(json);
            }
            return error;
        }catch(Exception e){
            logger.debug("004");
            return error;
        }
    }
}