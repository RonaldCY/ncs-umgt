package org.hkp.streams2.labelling.exception;

import lombok.Data;

@Data
public class SystemAccessDeniedException extends Exception{
    private Object result;//data object
    public SystemAccessDeniedException(String message) {
        super(message);
    }

    public SystemAccessDeniedException(String message, Object result) {
        super(message);
        this.result = result;
    }
}
