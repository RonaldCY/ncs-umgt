package org.hkp.streams2.base.controller;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dto.password_history.create.CreatePasswordHistoryRequest;
import org.hkp.streams2.base.dto.password_history.delete.DeletePasswordHistoryRequest;
import org.hkp.streams2.base.dto.password_history.search.SearchPasswordHistoryRequest;
import org.hkp.streams2.base.dto.password_history.update.UpdatePasswordHistoryRequest;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.response.ResponseWrapper;
import org.hkp.streams2.base.response.SystemResponseHelper;
import org.hkp.streams2.base.service.PasswordHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("internal-usr-mgmt-svc")
public class PasswordHistoryController {

    private final Logger logger = LogManager.getLogger(PasswordHistoryController.class);

    @Autowired
    private PasswordHistoryService passwordHistoryService;


    @PostMapping("/api/v1/external-svc/password-history")
    public ResponseEntity<ResponseWrapper> searchPasswordHistory(@RequestBody SearchPasswordHistoryRequest request){
        val result  = passwordHistoryService.searchQuery(request);
        return SystemResponseHelper.ok("Search PasswordHistory successfully", result);
    }

    @PostMapping("/api/v1/external-svc/password-history/create")
    public ResponseEntity<ResponseWrapper> createPasswordHistory(@RequestBody CreatePasswordHistoryRequest request,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType){
        val result = passwordHistoryService.createPasswordHistory(request, accId);
        return SystemResponseHelper.ok("Create PasswordHistory successfully", result);
    }

    @PostMapping("/api/v1/external-svc/password-history/{id}/update")
    public ResponseEntity<ResponseWrapper> updatePasswordHistory(@RequestBody UpdatePasswordHistoryRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType) throws SystemException {
        request.setId(id);
        val result = passwordHistoryService.updatePasswordHistory(request, accId);
        return SystemResponseHelper.ok("Update PasswordHistory successfully", result);
    }

    @PostMapping("/api/v1/external-svc/password-history/{id}/delete")
    public ResponseEntity<ResponseWrapper> deletePasswordHistory(@RequestBody DeletePasswordHistoryRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType) throws SystemException {
        request.setId(id);
        val result = passwordHistoryService.deletePasswordHistory(request, accId);
        return SystemResponseHelper.ok("Delete PasswordHistory successfully", result);
    }
}