package org.hkp.streams2.base.controller;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.response.ResponseWrapper;
import org.hkp.streams2.base.dto.role.create.CreateRoleRequest;
import org.hkp.streams2.base.dto.role.search.SearchRoleRequest;
import org.hkp.streams2.base.dto.role.update.UpdateRoleRequest;
import org.hkp.streams2.base.dto.role.delete.DeleteRoleRequest;
import org.hkp.streams2.base.response.SystemResponseHelper;
import org.hkp.streams2.base.service.RoleService;
import org.hkp.streams2.base.exception.SystemException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class RoleController {

    private final Logger logger = LogManager.getLogger(RoleController.class);

    @Autowired
    private RoleService roleService;


    @PostMapping("/api/v1/user-management-svc/role")
    public ResponseEntity<ResponseWrapper> searchRole(@RequestBody SearchRoleRequest request){
        val result  = roleService.searchQuery(request);
        return SystemResponseHelper.ok("Search Role successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/role/create")
    public ResponseEntity<ResponseWrapper> createRole(@RequestBody CreateRoleRequest request,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="accName") String accName){
        val result = roleService.createRole(request, accId);
        return SystemResponseHelper.ok("Create Role successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/role/{id}/update")
    public ResponseEntity<ResponseWrapper> updateRole(@RequestBody UpdateRoleRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="accName") String accName) throws SystemException {
        request.setId(id);
        val result = roleService.updateRole(request, accId);
        return SystemResponseHelper.ok("Update Role successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/role/{id}/delete")
    public ResponseEntity<ResponseWrapper> deleteRole(@RequestBody DeleteRoleRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="accName") String accName) throws SystemException {
        request.setId(id);
        val result = roleService.deleteRole(request, accId);
        return SystemResponseHelper.ok("Delete Role successfully", result);
    }
}