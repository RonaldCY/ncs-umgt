package org.hkp.streams2.base.controller;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dto.user_status.create.CreateUserStatusRequest;
import org.hkp.streams2.base.dto.user_status.delete.DeleteUserStatusRequest;
import org.hkp.streams2.base.dto.user_status.search.SearchUserStatusRequest;
import org.hkp.streams2.base.dto.user_status.update.UpdateUserStatusRequest;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.response.ResponseWrapper;
import org.hkp.streams2.base.response.SystemResponseHelper;
import org.hkp.streams2.base.service.UserStatusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("internal-usr-mgmt-svc")
public class UserStatusController {

    private final Logger logger = LogManager.getLogger(UserStatusController.class);

    @Autowired
    private UserStatusService userStatusService;


    @PostMapping("/api/v1/external-svc/user-status")
    public ResponseEntity<ResponseWrapper> searchUserStatus(@RequestBody SearchUserStatusRequest request){
        val result  = userStatusService.searchQuery(request);
        return SystemResponseHelper.ok("Search UserStatus successfully", result);
    }

    @PostMapping("/api/v1/external-svc/user-status/create")
    public ResponseEntity<ResponseWrapper> createUserStatus(@RequestBody CreateUserStatusRequest request,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType){
        val result = userStatusService.createUserStatus(request, accId);
        return SystemResponseHelper.ok("Create UserStatus successfully", result);
    }

    @PostMapping("/api/v1/external-svc/user-status/{id}/update")
    public ResponseEntity<ResponseWrapper> updateUserStatus(@RequestBody UpdateUserStatusRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType) throws SystemException {
        request.setId(id);
        val result = userStatusService.updateUserStatus(request, accId);
        return SystemResponseHelper.ok("Update UserStatus successfully", result);
    }

    @PostMapping("/api/v1/external-svc/user-status/{id}/delete")
    public ResponseEntity<ResponseWrapper> deleteUserStatus(@RequestBody DeleteUserStatusRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType) throws SystemException {
        request.setId(id);
        val result = userStatusService.deleteUserStatus(request, accId);
        return SystemResponseHelper.ok("Delete UserStatus successfully", result);
    }
}