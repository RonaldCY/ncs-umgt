package org.hkp.streams2.base.feign;

import com.alibaba.fastjson2.JSONObject;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "dpServiceClient", url = "${dp-service.url}", configuration = FeignClientConfiguration.class)
public interface DPServiceClient {
    @RequestMapping(method = RequestMethod.POST, value = "{requestURL}")
    public ResponseEntity<Object> getRequestForIntelSharingReportWithPost(@RequestBody JSONObject body,
                                                                          @RequestHeader HttpHeaders requestHeaders,
                                                                          @PathVariable("requestURL") String requestURL);
    @RequestMapping(method = RequestMethod.GET, value = "{requestURL}")
    public ResponseEntity<Object> getRequestForIntelSharingReportWithGet(@RequestHeader HttpHeaders requestHeaders,
                                                                         @PathVariable("requestURL") String requestURL);

}



