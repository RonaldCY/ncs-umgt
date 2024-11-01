package org.hkp.streams2.labelling.exception.advice;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.labelling.exception.SystemAccessDeniedException;
import org.hkp.streams2.labelling.exception.SystemException;
import org.hkp.streams2.labelling.response.ResponseWrapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice
@ResponseBody
public class GlobalExceptionHandler {

    private final Logger logger = LogManager.getLogger(GlobalExceptionHandler.class);
    /**
     * Custom Http Code: 530
     */
    @ExceptionHandler(value = SystemException.class)
    public ResponseEntity<ResponseWrapper> bizExceptionHandler(SystemException e) {
        logger.error("SystemException, msg: -> {}", e.getMessage());
        return ResponseEntity.status(530).body(new ResponseWrapper(e.getMessage(), e.getResult()));
    }

    @ExceptionHandler(value = SystemAccessDeniedException.class)
    public ResponseEntity<ResponseWrapper> accessDeniedExceptionHandler(SystemAccessDeniedException e) {
        logger.error("SystemAccessDeniedException, msg: -> {}", e.getMessage());
        return ResponseEntity.status(403).body(new ResponseWrapper(e.getMessage()));
    }
}
