package org.hkp.streams2.base.controller;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.response.ResponseWrapper;
import org.hkp.streams2.base.dto.user_role.create.CreateUserRoleRequest;
import org.hkp.streams2.base.dto.user_role.search.SearchUserRoleRequest;
import org.hkp.streams2.base.dto.user_role.update.UpdateUserRoleRequest;
import org.hkp.streams2.base.dto.user_role.delete.DeleteUserRoleRequest;
import org.hkp.streams2.base.response.SystemResponseHelper;
import org.hkp.streams2.base.service.UserRoleService;
import org.hkp.streams2.base.exception.SystemException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("internal-usr-mgmt-svc")
public class UserRoleController {

    private final Logger logger = LogManager.getLogger(UserRoleController.class);

    @Autowired
    private UserRoleService userRoleService;


    @PostMapping("/api/v1/user-management-svc/user-role")
    public ResponseEntity<ResponseWrapper> searchUserRole(@RequestBody SearchUserRoleRequest request){
        val result  = userRoleService.searchQuery(request);
        return SystemResponseHelper.ok("Search UserRole successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/user-role/create")
    public ResponseEntity<ResponseWrapper> createUserRole(@RequestBody CreateUserRoleRequest request,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType){
        val result = userRoleService.createUserRole(request, accId);
        return SystemResponseHelper.ok("Create UserRole successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/user-role/{id}/update")
    public ResponseEntity<ResponseWrapper> updateUserRole(@RequestBody UpdateUserRoleRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType) throws SystemException {
        request.setId(id);
        val result = userRoleService.updateUserRole(request, accId);
        return SystemResponseHelper.ok("Update UserRole successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/user-role/{id}/delete")
    public ResponseEntity<ResponseWrapper> deleteUserRole(@RequestBody DeleteUserRoleRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType) throws SystemException {
        request.setId(id);
        val result = userRoleService.deleteUserRole(request, accId);
        return SystemResponseHelper.ok("Delete UserRole successfully", result);
    }
}