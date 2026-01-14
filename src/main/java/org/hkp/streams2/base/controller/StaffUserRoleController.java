package org.hkp.streams2.base.controller;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dto.role.search.SearchRole;
import org.hkp.streams2.base.response.ResponseWrapper;
import org.hkp.streams2.base.dto.staff_user_role.create.CreateStaffUserRoleRequest;
import org.hkp.streams2.base.dto.staff_user_role.search.SearchStaffUserRoleRequest;
import org.hkp.streams2.base.dto.staff_user_role.update.UpdateStaffUserRoleRequest;
import org.hkp.streams2.base.dto.staff_user_role.delete.DeleteStaffUserRoleRequest;
import org.hkp.streams2.base.response.SystemResponseHelper;
import org.hkp.streams2.base.service.StaffUserRoleService;
import org.hkp.streams2.base.exception.SystemException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("internal-usr-mgmt-svc")
public class StaffUserRoleController {

    private final Logger logger = LogManager.getLogger(StaffUserRoleController.class);

    @Autowired
    private StaffUserRoleService staffUserRoleService;


    @PostMapping("/api/v1/user-management-svc/role/search-external/staff-role-list")
    public ResponseEntity<ResponseWrapper> searchSelectRoleList(@RequestBody SearchRole request,
                                                                @RequestHeader(value="accUi") String accUi,
                                                                @RequestHeader(value="accId") String accId,
                                                                @RequestHeader(value="accName") String accName,
                                                                @RequestHeader(value="loginType") String loginType){
        val result  = staffUserRoleService.searchStaffSelectRoleList(request,accId,loginType);
        return SystemResponseHelper.ok("Search External Staff User Select Role List successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/staff-user-role")
    public ResponseEntity<ResponseWrapper> searchStaffUserRole(@RequestBody SearchStaffUserRoleRequest request){
        val result  = staffUserRoleService.searchQuery(request);
        return SystemResponseHelper.ok("Search StaffUserRole successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/staff-user-role/create")
    public ResponseEntity<ResponseWrapper> createStaffUserRole(@RequestBody CreateStaffUserRoleRequest request,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType){
        val result = staffUserRoleService.createStaffUserRole(request, accId);
        return SystemResponseHelper.ok("Create StaffUserRole successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/staff-user-role/{id}/update")
    public ResponseEntity<ResponseWrapper> updateStaffUserRole(@RequestBody UpdateStaffUserRoleRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType) throws SystemException {
        request.setId(id);
        val result = staffUserRoleService.updateStaffUserRole(request, accId);
        return SystemResponseHelper.ok("Update StaffUserRole successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/staff-user-role/{id}/delete")
    public ResponseEntity<ResponseWrapper> deleteStaffUserRole(@RequestBody DeleteStaffUserRoleRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType) throws SystemException {
        request.setId(id);
        val result = staffUserRoleService.deleteStaffUserRole(request, accId);
        return SystemResponseHelper.ok("Delete StaffUserRole successfully", result);
    }
}