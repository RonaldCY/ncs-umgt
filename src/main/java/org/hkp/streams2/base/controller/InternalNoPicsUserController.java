package org.hkp.streams2.base.controller;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dto.internal_no_pics_user.create.CreateInternalNoPicsUserReq;
import org.hkp.streams2.base.dto.internal_no_pics_user.create.CreateInternalNoPicsUserRequest;
import org.hkp.streams2.base.dto.internal_no_pics_user.delete.DeleteInternalNoPicsUserRequest;
import org.hkp.streams2.base.dto.internal_no_pics_user.search.InternalNoPicsUserDetails;
import org.hkp.streams2.base.dto.internal_no_pics_user.search.SearchInternalNoPicsUserRequest;
import org.hkp.streams2.base.dto.internal_no_pics_user.search.SearchNoPicsUserRequest;
import org.hkp.streams2.base.dto.internal_no_pics_user.update.UpdateInternalNoPicsUserRequest;
import org.hkp.streams2.base.dto.internal_pics_user.search.SrchAllUserResult;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.response.ResponseWrapper;
import org.hkp.streams2.base.response.SystemResponseHelper;
import org.hkp.streams2.base.service.InternalNoPicsUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class InternalNoPicsUserController {

    private final Logger logger = LogManager.getLogger(InternalNoPicsUserController.class);

    @Autowired
    private InternalNoPicsUserService internalNoPicsUserService;


    @PostMapping("/api/v1/internal-usr-mgmt-svc/internal-no-pics-user")
    public ResponseEntity<ResponseWrapper> searchInternalNoPicsUser(@RequestBody SearchInternalNoPicsUserRequest request){
        val result  = internalNoPicsUserService.searchQuery(request);
        return SystemResponseHelper.ok("Search InternalNoPicsUser successfully", result);
    }

    @PostMapping("/api/v1/internal-usr-mgmt-svc/internal-no-pics-user/create")
    public ResponseEntity<ResponseWrapper> createInternalNoPicsUser(@RequestBody CreateInternalNoPicsUserRequest request,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="accName") String accName){
        val result = internalNoPicsUserService.createInternalNoPicsUser(request, accId);
        return SystemResponseHelper.ok("Create InternalNoPicsUser successfully", result);
    }

    @PostMapping("/api/v1/internal-usr-mgmt-svc/internal-no-pics-user/{id}/update")
    public ResponseEntity<ResponseWrapper> updateInternalNoPicsUser(@RequestBody UpdateInternalNoPicsUserRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="accName") String accName) throws SystemException {
        request.setId(id);
        val result = internalNoPicsUserService.updateInternalNoPicsUser(request, accId);
        return SystemResponseHelper.ok("Update InternalNoPicsUser successfully", result);
    }

    @PostMapping("/api/v1/internal-usr-mgmt-svc/internal-no-pics-user/{id}/delete")
    public ResponseEntity<ResponseWrapper> deleteInternalNoPicsUser(@RequestBody DeleteInternalNoPicsUserRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="accName") String accName) throws SystemException {
        request.setId(id);
        val result = internalNoPicsUserService.deleteInternalNoPicsUser(request, accId);
        return SystemResponseHelper.ok("Delete InternalNoPicsUser successfully", result);
    }

    @PostMapping("/api/v1/internal-usr-mgmt-svc/internal-no-pics-user/search-no-pics-user")
    public ResponseEntity<ResponseWrapper> searchInternalNoPics(@RequestBody SearchNoPicsUserRequest request,
                                                         @RequestHeader(value="accUi") String accUi,
                                                         @RequestHeader(value="accId") String accId,
                                                         @RequestHeader(value="accName") String accName) throws SystemException {

        val result = internalNoPicsUserService.searchInternalNoPics(request);
        return SystemResponseHelper.ok("Search InternalNoPicsUser successfully", result);
    }

    @PostMapping("/api/v1/internal-usr-mgmt-svc/internal-no-pics-user/create-internal-no-pics-user")
    public ResponseEntity<ResponseWrapper> createUserProfile(@RequestBody CreateInternalNoPicsUserReq request,
                                                             @RequestHeader(value="accUi") String accUi,
                                                             @RequestHeader(value="accId") String accId,
                                                             @RequestHeader(value="accName") String accName){
        val result = internalNoPicsUserService.createInternalNoPics(request, accId);
        return SystemResponseHelper.ok("Create InternalNoPicsUser successfully", result);
    }

    @PostMapping("/api/v1/internal-usr-mgmt-svc/internal-no-pics-user/load-user-no-pics")
    public ResponseEntity<ResponseWrapper> loadUserProfile(@RequestBody SrchAllUserResult request,
                                                           @RequestHeader(value="accUi") String accUi,
                                                           @RequestHeader(value="accId") String accId,
                                                           @RequestHeader(value="accName") String accName){
        val result = internalNoPicsUserService.loadInternalNoPicsUser(request);
        return SystemResponseHelper.ok("Load InternalNoPicsUser successfully", result);
    }

    @PostMapping("/api/v1/internal-usr-mgmt-svc/internal-no-pics-user/upd-user-no-pics")
    public ResponseEntity<ResponseWrapper> updateUserProfile(@RequestBody InternalNoPicsUserDetails request,
                                                             @RequestHeader(value="accUi") String accUi,
                                                             @RequestHeader(value="accId") String accId,
                                                             @RequestHeader(value="accName") String accName){
        val result = internalNoPicsUserService.updateInternalNoPics(request,accId);
        return SystemResponseHelper.ok("update InternalNoPicsUser successfully", result);
    }

    @PostMapping("/api/v1/internal-usr-mgmt-svc/internal-no-pics-user/delete-user-no-pics")
    public ResponseEntity<ResponseWrapper> deletedUserProfile(@RequestBody SrchAllUserResult request,
                                                              @RequestHeader(value="accUi") String accUi,
                                                              @RequestHeader(value="accId") String accId,
                                                              @RequestHeader(value="accName") String accName){
        val result = internalNoPicsUserService.deletedInternalNoPics(request,accId);
        return SystemResponseHelper.ok("delete InternalNoPicsUser successfully", result);
    }

}