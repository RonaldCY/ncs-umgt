package org.hkp.streams2.base.feign;

import com.alibaba.fastjson2.JSONObject;

import org.hkp.streams2.base.model.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@FeignClient(name = "userManagementServiceClient", url = "${dp-service.url}", configuration = FeignClientConfiguration.class)
public interface UserManagementServiceClient {
    @PostMapping(path = "/api/v1/user-managements/user")
    public User getUserByUsername(@RequestParam("username") String username);
//    @RequestMapping(method = RequestMethod.POST, value = "{requestURL}")
//    public ResponseEntity<Object> getRequestForUserManagementWithPost(@RequestBody JSONObject body,
//                                                                      @RequestHeader HttpHeaders requestHeaders,
//                                                                      @PathVariable("requestURL") String requestURL);

    @RequestMapping(method = RequestMethod.GET, value = "GetUserAttribute")
    public ResponseEntity<Object> getRequestForUserManagementWithGet(@RequestHeader HttpHeaders requestHeaders,
                                                                     @PathVariable("requestURL") String requestURL,
                                                                     @RequestParam Map<String, String> queryParams);

//    @RequestMapping(method = RequestMethod.POST, value = "{requestURL}")
//    public ResponseEntity<Object> getRequestForHkpfUserManagementWithPost(@RequestBody JSONObject body,
//                                                                          @RequestHeader HttpHeaders requestHeaders,
//                                                                          @PathVariable("requestURL") String requestURL);
//
//    @RequestMapping(method = RequestMethod.GET, value = "{requestURL}")
//    public ResponseEntity<Object> getRequestForHkpfUserManagementWithGet(@RequestHeader HttpHeaders requestHeaders,
//                                                                         @PathVariable("requestURL") String requestURL);
//
//    @RequestMapping(method = RequestMethod.POST, value = "{requestURL}")
//    public ResponseEntity<String> loginForInternalUser(@RequestBody JSONObject body,
//                                                       @RequestHeader HttpHeaders requestHeaders,
//                                                       @PathVariable("requestURL") String requestURL);
//
//    @RequestMapping(method = RequestMethod.POST, value = "{requestURL}")
//    public ResponseEntity<String> generateDpToken(@RequestBody JSONObject body,
//                                                  @RequestHeader HttpHeaders requestHeaders,
//                                                  @PathVariable("requestURL") String requestURL);
//
//    @RequestMapping(method = RequestMethod.POST, value = "{requestURL}")
//    public ResponseEntity<String> loginForDP(@RequestBody JSONObject body,
//                                             @RequestHeader HttpHeaders requestHeaders,
//                                             @PathVariable("requestURL") String requestURL);
//
//    @RequestMapping(method = RequestMethod.POST, value = "{requestURL}")
//    public ResponseEntity<String> loginForNonPics(@RequestBody JSONObject body,
//                                                  @RequestHeader HttpHeaders requestHeaders,
//                                                  @PathVariable("requestURL") String requestURL);
//
//    @RequestMapping(method = RequestMethod.GET, value = "{requestURL}")
//    public ResponseEntity<Object> getRequestForAuthorizationWithGet(@RequestHeader HttpHeaders requestHeaders,
//                                                                    @PathVariable("requestURL") String requestURL);
//
//    @RequestMapping(method = RequestMethod.POST, value = "{requestURL}")
//    public ResponseEntity<Object> getRequestForUserInfoWithPost(@RequestBody JSONObject body, @RequestHeader HttpHeaders requestHeaders
//            ,   @PathVariable("requestURL") String requestURL);
//
//    @RequestMapping(method = RequestMethod.POST, value = "{requestURL}")
//    public ResponseEntity<Object> getUserManagementUserInfoService(@RequestHeader HttpHeaders requestHeaders
//            ,   @PathVariable("requestURL") String requestURL);
//
//    @RequestMapping(method = RequestMethod.POST, value = "{requestURL}")
//    public ResponseEntity<Object> getUserManagementUserInfoServicePost(@RequestBody JSONObject body, @RequestHeader HttpHeaders requestHeaders
//            ,   @PathVariable("requestURL") String requestURL);
//
//    @RequestMapping(method = RequestMethod.POST, value = "{requestURL}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//    public ResponseEntity<Object> uploadFileToUserManagementServiceWithPost(@RequestPart(value = "file") MultipartFile file,
//                                                                            @RequestHeader HttpHeaders requestHeaders,
//                                                                            @PathVariable("requestURL") String requestURL);
//    @RequestMapping(method = RequestMethod.POST, value = "{requestURL}")
//    public ResponseEntity<byte[]> downloadImportUserTemplate(@RequestHeader HttpHeaders requestHeaders,
//                                                             @PathVariable("requestURL") String requestURL);
//
//    @RequestMapping(method = RequestMethod.POST, value = "{requestURL}")
//    public ResponseEntity<byte[]> getRequestForExportWithPost(@RequestBody JSONObject body,
//                                                              @RequestHeader HttpHeaders requestHeaders,
//                                                              @PathVariable("requestURL") String requestURL);
//
//    @RequestMapping(method = RequestMethod.GET, value = "{requestURL}")
//    public ResponseEntity<byte[]> getRequestForExportWithGet(@RequestHeader HttpHeaders requestHeaders,
//                                                             @PathVariable("requestURL") String requestURL);
//
//    @RequestMapping(method = RequestMethod.POST, value = "{requestURL}")
//    public ResponseEntity<Object> getUserManagementUpdCaseRefService(@RequestBody JSONObject body,
//                                                                     @RequestHeader HttpHeaders requestHeaders,
//                                                                     @PathVariable("requestURL") String requestURL);
//
//    @RequestMapping(method = RequestMethod.GET, value = "{requestURL}")
//    public ResponseEntity<Object> getUserManagementLoadCaseRefService(@RequestHeader HttpHeaders requestHeaders,
//                                                                      @PathVariable("requestURL") String requestURL);


}
