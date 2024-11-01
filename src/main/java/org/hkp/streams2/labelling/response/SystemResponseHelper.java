package org.hkp.streams2.labelling.response;

import org.springframework.http.ResponseEntity;

public class SystemResponseHelper {
    public static ResponseEntity<ResponseWrapper> ok(String message, Object responseObject) {
        return ResponseEntity.ok(new ResponseWrapper(message, responseObject));
    }
}
