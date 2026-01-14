package org.hkp.streams2.base.controller;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dto.internal_pics_user.search.SrchAllUserResult;
import org.hkp.streams2.base.dto.streams2_org.search.SearchStreamsOrgRequest;
import org.hkp.streams2.base.response.ResponseWrapper;
import org.hkp.streams2.base.dto.streams2_org.create.CreateStreams2OrgRequest;
import org.hkp.streams2.base.dto.streams2_org.search.SearchStreams2OrgRequest;
import org.hkp.streams2.base.dto.streams2_org.update.UpdateStreams2OrgRequest;
import org.hkp.streams2.base.dto.streams2_org.delete.DeleteStreams2OrgRequest;
import org.hkp.streams2.base.response.SystemResponseHelper;
import org.hkp.streams2.base.service.Streams2OrgService;
import org.hkp.streams2.base.exception.SystemException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("internal-usr-mgmt-svc")
public class Streams2OrgController {

    private final Logger logger = LogManager.getLogger(Streams2OrgController.class);

    @Autowired
    private Streams2OrgService streams2OrgService;

    @GetMapping("/api/v1/external-svc/streams2-org/industry-category/map")
    public ResponseEntity<ResponseWrapper> getBankMap(@RequestHeader(value="accUi") String accUi,
                                                      @RequestHeader(value="accId") String accId
//                                                     , @RequestHeader(value="loginType") String loginType
    ){
        val result = streams2OrgService.getIndustryCategoryMap();
        return SystemResponseHelper.ok("Search Industry Category successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/streams2-org/search")
    public ResponseEntity<ResponseWrapper> searchOrg(@RequestBody SearchStreamsOrgRequest request,
                                                     @RequestHeader(value="accUi") String accUi,
                                                     @RequestHeader(value="accId") String accId,
                                                     @RequestHeader(value="loginType") String loginType){
        val result  = streams2OrgService.searchStreamsOrg(request,accId,loginType);
        return SystemResponseHelper.ok("Search Streams Org successfully", result);
    }

    @GetMapping("/api/v1/user-management-svc/streams2-org/load-streams-org/{id}")
    public ResponseEntity<ResponseWrapper> loadStreamsOrg(@PathVariable("id") Long id,
                                                           @RequestHeader(value="accUi") String accUi,
                                                           @RequestHeader(value="accId") String accId,
                                                           @RequestHeader(value="loginType") String loginType){
        val result = streams2OrgService.loadStreamsOrgDetail(id,accId,loginType,"view");
        return SystemResponseHelper.ok("Load Streams Org successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/streams2-org")
    public ResponseEntity<ResponseWrapper> searchStreams2Org(@RequestBody SearchStreams2OrgRequest request){
        val result  = streams2OrgService.searchQuery(request);
        return SystemResponseHelper.ok("Search Streams2Org successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/streams2-org/create")
    public ResponseEntity<ResponseWrapper> createStreams2Org(@RequestBody CreateStreams2OrgRequest request,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType) throws SystemException {
        if (ObjectUtils.isEmpty(request)) throw new SystemException("Request cannot be empty", null);

        val result = streams2OrgService.createStreams2Org(request, accId,loginType);
        return SystemResponseHelper.ok("Create Streams2Org successfully", result);
    }


    @PostMapping("/api/v1/user-management-svc/streams2-org/{id}/update")
    public ResponseEntity<ResponseWrapper> updateStreams2Org(@RequestBody UpdateStreams2OrgRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType) throws SystemException {
        request.setId(id);
        val result = streams2OrgService.updateStreams2Org(request, accId,loginType);
        return SystemResponseHelper.ok("Update Streams2Org successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/streams2-org/{id}/delete")
    public ResponseEntity<ResponseWrapper> deleteStreams2Org(@RequestBody DeleteStreams2OrgRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType) throws SystemException {
        request.setId(id);
        val result = streams2OrgService.deleteStreams2Org(request, accId,loginType);
        return SystemResponseHelper.ok("Delete Streams2Org successfully", result);
    }
}