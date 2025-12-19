package org.hkp.streams2.base.feign;

public class FeignException extends Exception{

    private Object errorObj;

    private int errorStatusCode;

    public int getErrorStatusCode() {
        return errorStatusCode;
    }

    public void setErrorStatusCode(int errorStatusCode) {
        this.errorStatusCode = errorStatusCode;
    }

    public Object getErrorObj() {
        return errorObj;
    }

    public void setErrorObj(Object errorObj) {
        this.errorObj = errorObj;
    }
}
