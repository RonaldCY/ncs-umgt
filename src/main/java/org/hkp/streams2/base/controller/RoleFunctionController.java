package org.hkp.streams2.base.controller;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.response.ResponseWrapper;
import org.hkp.streams2.base.dto.role_function.create.CreateRoleFunctionRequest;
import org.hkp.streams2.base.dto.role_function.search.SearchRoleFunctionRequest;
import org.hkp.streams2.base.dto.role_function.update.UpdateRoleFunctionRequest;
import org.hkp.streams2.base.dto.role_function.delete.DeleteRoleFunctionRequest;
import org.hkp.streams2.base.response.SystemResponseHelper;
import org.hkp.streams2.base.service.RoleFunctionService;
import org.hkp.streams2.base.exception.SystemException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("internal-usr-mgmt-svc")
public class RoleFunctionController {

    private final Logger logger = LogManager.getLogger(RoleFunctionController.class);

    @Autowired
    private RoleFunctionService roleFunctionService;


    @PostMapping("/api/v1/user-management-svc/role-function")
    public ResponseEntity<ResponseWrapper> searchRoleFunction(@RequestBody SearchRoleFunctionRequest request){
        val result  = roleFunctionService.searchQuery(request);
        return SystemResponseHelper.ok("Search RoleFunction successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/role-function/create")
    public ResponseEntity<ResponseWrapper> createRoleFunction(@RequestBody CreateRoleFunctionRequest request,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType){
        val result = roleFunctionService.createRoleFunction(request, accId);
        return SystemResponseHelper.ok("Create RoleFunction successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/role-function/{id}/update")
    public ResponseEntity<ResponseWrapper> updateRoleFunction(@RequestBody UpdateRoleFunctionRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType) throws SystemException {
        request.setId(id);
        val result = roleFunctionService.updateRoleFunction(request, accId);
        return SystemResponseHelper.ok("Update RoleFunction successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/role-function/{id}/delete")
    public ResponseEntity<ResponseWrapper> deleteRoleFunction(@RequestBody DeleteRoleFunctionRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType) throws SystemException {
        request.setId(id);
        val result = roleFunctionService.deleteRoleFunction(request, accId);
        return SystemResponseHelper.ok("Delete RoleFunction successfully", result);
    }
}