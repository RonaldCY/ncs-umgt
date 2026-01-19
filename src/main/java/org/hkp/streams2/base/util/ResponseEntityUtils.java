package org.hkp.streams2.base.util;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;

public class ResponseEntityUtils {

    public static <T> ResponseEntity<T> buildResponse(ResponseEntity<T> originalResponse) {
        HttpHeaders responseHeaders = new HttpHeaders();
        responseHeaders.putAll(originalResponse.getHeaders());
        responseHeaders.remove("Content-Length");

        return new ResponseEntity<>(
                originalResponse.getBody(),
                responseHeaders,
                originalResponse.getStatusCode()
        );
    }
}
