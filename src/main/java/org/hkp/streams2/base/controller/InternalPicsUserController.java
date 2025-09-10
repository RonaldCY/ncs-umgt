package org.hkp.streams2.base.controller;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dto.internal_pics_user.create.CreateInternalPicsUserRequest;
import org.hkp.streams2.base.dto.internal_pics_user.create.CreateUserProfileReq;
import org.hkp.streams2.base.dto.internal_pics_user.delete.DeleteInternalPicsUserRequest;
import org.hkp.streams2.base.dto.internal_pics_user.search.InternalUserDetails;
import org.hkp.streams2.base.dto.internal_pics_user.search.SearchInternalPicsUserRequest;
import org.hkp.streams2.base.dto.internal_pics_user.search.SearchUserRequest;
import org.hkp.streams2.base.dto.internal_pics_user.search.SrchAllUserResult;
import org.hkp.streams2.base.dto.internal_pics_user.update.UpdCaseRefReq;
import org.hkp.streams2.base.dto.internal_pics_user.update.UpdateInternalPicsUserRequest;
import org.hkp.streams2.base.dto.role.search.SearchRole;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.response.ResponseWrapper;
import org.hkp.streams2.base.response.SystemResponseHelper;
import org.hkp.streams2.base.service.InternalPicsUserService;
import org.hkp.streams2.base.service.RoleService;
import org.hkp.streams2.base.service.SysMailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class InternalPicsUserController {

    private final Logger logger = LogManager.getLogger(InternalPicsUserController.class);

    @Autowired
    private InternalPicsUserService internalPicsUserService;

    @Autowired
    private RoleService roleService;

    @Autowired
    private SysMailService sysMailService;


    @PostMapping("/api/v1/internal-usr-mgmt-svc/internal-pics-user")
    public ResponseEntity<ResponseWrapper> searchInternalPicsUser(@RequestBody SearchInternalPicsUserRequest request){
        val result  = internalPicsUserService.searchQuery(request);
        return SystemResponseHelper.ok("Search InternalPicsUser successfully", result);
    }

    @PostMapping("/api/v1/internal-usr-mgmt-svc/internal-pics-user/create")
    public ResponseEntity<ResponseWrapper> createInternalPicsUser(@RequestBody CreateInternalPicsUserRequest request,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="accName") String accName){
        val result = internalPicsUserService.createInternalPicsUser(request, accId);
        return SystemResponseHelper.ok("Create InternalPicsUser successfully", result);
    }

    @PostMapping("/api/v1/internal-usr-mgmt-svc/internal-pics-user/{id}/update")
    public ResponseEntity<ResponseWrapper> updateInternalPicsUser(@RequestBody UpdateInternalPicsUserRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="accName") String accName) throws SystemException {
        request.setId(id);
        val result = internalPicsUserService.updateInternalPicsUser(request, accId);
        return SystemResponseHelper.ok("Update InternalPicsUser successfully", result);
    }

    @PostMapping("/api/v1/internal-usr-mgmt-svc/internal-pics-user/{id}/delete")
    public ResponseEntity<ResponseWrapper> deleteInternalPicsUser(@RequestBody DeleteInternalPicsUserRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="accName") String accName) throws SystemException {
        request.setId(id);
        val result = internalPicsUserService.deleteInternalPicsUser(request, accId);
        return SystemResponseHelper.ok("Delete InternalPicsUser successfully", result);
    }


    @PostMapping("/api/v1/user-management-svc/role/search-internal/user-role-list")
    public ResponseEntity<ResponseWrapper> searchSelectRoleList(@RequestBody SearchRole request,
                                                                @RequestHeader(value="accUi") String accUi,
                                                                @RequestHeader(value="accId") String accId,
                                                                @RequestHeader(value="accName") String accName){
        request.setRoleType("I");
        val result  = roleService.searchSelectRoleList(request);
        return SystemResponseHelper.ok("Search Internal User Select Role List successfully", result);
    }

    @PostMapping("/api/v1/internal-usr-mgmt-svc/internal-pics-user/fetch-user-list")
    public ResponseEntity<ResponseWrapper> fetchAllUsers(@RequestBody SearchUserRequest request,
                                                                  @RequestHeader(value="accUi") String accUi,
                                                                  @RequestHeader(value="accId") String accId,
                                                                  @RequestHeader(value="accName") String accName) throws SystemException {

        val result = internalPicsUserService.fetchAllUsers(request);
        return SystemResponseHelper.ok("Search Internal User successfully", result);
    }

    @PostMapping("/api/v1/internal-usr-mgmt-svc/internal-pics-user/create-internal-user")
    public ResponseEntity<ResponseWrapper> createUserProfile(@RequestBody CreateUserProfileReq request,
                                                                  @RequestHeader(value="accUi") String accUi,
                                                                  @RequestHeader(value="accId") String accId,
                                                                  @RequestHeader(value="accName") String accName){
        val result = internalPicsUserService.createUserProfile(request, accId);
        return SystemResponseHelper.ok("Create successfully", result);
    }

    /*@PostMapping("/api/v1/internal-usr-mgmt-svc/internal-pics-user/load-user-profile")
    public ResponseEntity<ResponseWrapper> loadUserProfile(@RequestBody SrchAllUserResult request,
                                                             @RequestHeader(value="accUi") String accUi,
                                                             @RequestHeader(value="accId") String accId,
                                                             @RequestHeader(value="accName") String accName){
        val result = internalPicsUserService.loadUserProfile(request);
        return SystemResponseHelper.ok("Load InternalPicsUser successfully", result);
    }

    @PostMapping("/api/v1/internal-usr-mgmt-svc/internal-pics-user/upd-user-profile")
    public ResponseEntity<ResponseWrapper> updateUserProfile(@RequestBody InternalUserDetails request,
                                                           @RequestHeader(value="accUi") String accUi,
                                                           @RequestHeader(value="accId") String accId,
                                                           @RequestHeader(value="accName") String accName){
        val result = internalPicsUserService.updateUserProfile(request,accId);
        return SystemResponseHelper.ok("update InternalPicsUser successfully", result);
    }*/

    @PostMapping("/api/v1/internal-usr-mgmt-svc/internal-pics-user/delete-user-profile")
    public ResponseEntity<ResponseWrapper> deletedUserProfile(@RequestBody SrchAllUserResult request,
                                                           @RequestHeader(value="accUi") String accUi,
                                                           @RequestHeader(value="accId") String accId,
                                                           @RequestHeader(value="accName") String accName){
        val result = internalPicsUserService.deletedUserProfile(request,accId);
        return SystemResponseHelper.ok("delete InternalPicsUser successfully", result);
    }

    @PostMapping("/api/v1/internal-usr-mgmt-svc/internal-pics-user/chg-case-ref")
    public ResponseEntity<ResponseWrapper> updCaseRefByUserId(@RequestBody UpdCaseRefReq request,
                                                              @RequestHeader(value="accUi") String accUi,
                                                              @RequestHeader(value="accId") String accId,
                                                              @RequestHeader(value="accName") String accName)throws SystemException{
        val result = internalPicsUserService.updCaseRefByUserId(request,accId);
        return SystemResponseHelper.ok("Change Case Reference successfully", result);
    }

    @GetMapping("/api/v1/internal-usr-mgmt-svc/internal-pics-user/load-case-ref")
    public ResponseEntity<ResponseWrapper> updCaseRefByUserId(@RequestHeader(value="accUi") String accUi,
                                                              @RequestHeader(value="accId") String accId,
                                                              @RequestHeader(value="accName") String accName)throws SystemException{
        val result = internalPicsUserService.loadCaseRefByUserId(accId);
        return SystemResponseHelper.ok("Load Case Reference successfully", result);
    }

}