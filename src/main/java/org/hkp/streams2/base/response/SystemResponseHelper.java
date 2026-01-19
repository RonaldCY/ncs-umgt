package org.hkp.streams2.base.response;

import org.springframework.http.ResponseEntity;

public class SystemResponseHelper {
    public static ResponseEntity<ResponseWrapper> ok(String message, Object responseObject) {
        return ResponseEntity.ok(new ResponseWrapper(message, responseObject));
    }
    public static ResponseEntity<ResponseWrapper> notFound() {
        return ResponseEntity.notFound().build();
    }
}
