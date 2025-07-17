package org.hkp.streams2.base.controller;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dto.internal_no_pics_user.create.CreateInternalNoPicsUserRequest;
import org.hkp.streams2.base.dto.internal_no_pics_user.delete.DeleteInternalNoPicsUserRequest;
import org.hkp.streams2.base.dto.internal_no_pics_user.search.SearchInternalNoPicsUserRequest;
import org.hkp.streams2.base.dto.internal_no_pics_user.update.UpdateInternalNoPicsUserRequest;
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
}