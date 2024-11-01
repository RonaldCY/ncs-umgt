package org.hkp.streams2.labelling.exception;

import lombok.Data;

@Data
public class SystemException extends Exception{
    private Object result;//data object
    public SystemException(String message) {
        super(message);
    }

    public SystemException(String message, Object result) {
        super(message);
        this.result = result;
    }
}
