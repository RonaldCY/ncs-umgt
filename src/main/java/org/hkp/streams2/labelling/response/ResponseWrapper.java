package org.hkp.streams2.labelling.response;

import lombok.Data;

@Data
public class ResponseWrapper {
    private String message;
    private Object result;//data object

    public ResponseWrapper(){
    }

    public ResponseWrapper(String message){
        this.message = message;
    }

    public ResponseWrapper(Object result){
        this.result=result;
    }

    public ResponseWrapper(String message, Object result){
        this.message = message;
        this.result=result;
    }
}
