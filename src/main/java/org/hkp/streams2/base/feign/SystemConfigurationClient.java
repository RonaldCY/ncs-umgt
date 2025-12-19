package org.hkp.streams2.base.feign;

import com.alibaba.fastjson2.JSONObject;
import org.hkp.streams2.base.model.ConfigTableData;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "SystemConfigurationClient", url = "${system-config-service.url}", configuration = FeignClientConfiguration.class)
public interface SystemConfigurationClient {
    @PostMapping("/api/v1/system-administration/config-table")
    public ConfigTableData getConfigTableDataByKeyAndType(@RequestParam("configKey") String configKey,
                                                          @RequestParam("configType") String configType);
    @RequestMapping(method = RequestMethod.POST, value = "{requestURL}")
    public ResponseEntity<Object> getRequestForSystemConfigurationWithPost(@RequestBody JSONObject body,
                                                                                    @RequestHeader HttpHeaders requestHeaders,
                                                                                    @PathVariable("requestURL") String requestURL);

    @RequestMapping(method = RequestMethod.GET, value = "{requestURL}")
    public ResponseEntity<Object> getRequestForSystemConfigurationWithGet(@RequestHeader HttpHeaders requestHeaders,
                                                                                   @PathVariable("requestURL") String requestURL);


}
