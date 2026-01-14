package org.hkp.streams2.base.controller;

import lombok.val;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dto.role.create.CreateRoleAndFunctionRequest;
import org.hkp.streams2.base.dto.role.create.mapper.CreateRoleMapper;
import org.hkp.streams2.base.dto.role.search.SearchRole;
import org.hkp.streams2.base.dto.role.update.UpdateRoleAndFunctionRequest;
import org.hkp.streams2.base.model.Role;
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
@RequestMapping("internal-usr-mgmt-svc")
public class RoleController {

    private final Logger logger = LogManager.getLogger(RoleController.class);

    @Autowired
    private RoleService roleService;

    @GetMapping("/api/v1/user-management-svc/role/search-detail/{id}")
    public ResponseEntity<ResponseWrapper> getRoleDetail(@PathVariable("id") Long id,
                                                          @RequestHeader(value="accUi") String accUi,
                                                          @RequestHeader(value="accId") String accId,
                                                          @RequestHeader(value="loginType") String loginType){
        val result  = roleService.getRoleDetail(id,accId,loginType);
        return SystemResponseHelper.ok("Search Role Detail successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/role/search-role-list")
    public ResponseEntity<ResponseWrapper> searchRoleList(@RequestBody SearchRole request,
                                                          @RequestHeader(value="accUi") String accUi,
                                                          @RequestHeader(value="accId") String accId
                                                        , @RequestHeader(value="loginType") String loginType
    ){
        val result  = roleService.searchRoleList(request,accId,loginType);
        return SystemResponseHelper.ok("Search Role List successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/role/create-role")
    public ResponseEntity<ResponseWrapper> createRoleFunction(@RequestBody CreateRoleAndFunctionRequest request,
                                                      @RequestHeader(value="accUi") String accUi,
                                                      @RequestHeader(value="accId") String accId,
                                                      @RequestHeader(value="loginType") String loginType) throws SystemException {
        String validationRoleName = roleService.validationRoleName(CreateRoleMapper.INSTANCE.dtoToUpdateModel(request));
        if (StringUtils.isNotBlank(validationRoleName)) throw new SystemException(validationRoleName);

        val result = roleService.createRoleFunction(request, accId,loginType);
        return SystemResponseHelper.ok("Create Role successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/role/update-role")
    public ResponseEntity<ResponseWrapper> updateRoleFunction(@RequestBody UpdateRoleAndFunctionRequest request,
                                                              @RequestHeader(value="accUi") String accUi,
                                                              @RequestHeader(value="accId") String accId,
                                                              @RequestHeader(value="loginType") String loginType) throws SystemException {
        String validationRoleName = roleService.validationRoleName(request);
        if (StringUtils.isNotBlank(validationRoleName)) throw new SystemException(validationRoleName);

        val result = roleService.updateRoleFunction(request, accId,loginType);
        return SystemResponseHelper.ok("Update Role successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/role/delete-role")
    public void deleteRole(@RequestBody Role roleRequest,
                                                         @RequestHeader(value="accUi") String accUi,
                                                         @RequestHeader(value="accId") String accId,
                                                         @RequestHeader(value="loginType") String loginType) throws SystemException {
        if (roleRequest.getRoleName().equals("General User")) throw new SystemException("The General User role is not allowed to be deleted",null);

        roleService.deleteRoleFunction(roleRequest,accId,loginType);
    }

    @PostMapping("/api/v1/user-management-svc/role")
    public ResponseEntity<ResponseWrapper> searchRole(@RequestBody SearchRoleRequest request,
                                                      @RequestHeader(value="accUi") String accUi,
                                                      @RequestHeader(value="accId") String accId,
                                                      @RequestHeader(value="loginType") String loginType){
        val result  = roleService.searchQuery(request);
        return SystemResponseHelper.ok("Search Role successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/role/create")
    public ResponseEntity<ResponseWrapper> createRole(@RequestBody CreateRoleRequest request,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType){
        val result = roleService.createRole(request, accId);
        return SystemResponseHelper.ok("Create Role successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/role/{id}/update")
    public ResponseEntity<ResponseWrapper> updateRole(@RequestBody UpdateRoleRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType) throws SystemException {
        request.setId(id);
        val result = roleService.updateRole(request, accId);
        return SystemResponseHelper.ok("Update Role successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/role/{id}/delete")
    public ResponseEntity<ResponseWrapper> deleteRole(@RequestBody DeleteRoleRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType) throws SystemException {
        request.setId(id);
        val result = roleService.deleteRole(request, accId);
        return SystemResponseHelper.ok("Delete Role successfully", result);
    }
}