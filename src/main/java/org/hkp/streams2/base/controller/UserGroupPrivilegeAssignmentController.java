package org.hkp.streams2.base.controller;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dto.user_group_privilege_assignment.create.CreateUserGroupPrivilegeAssignmentRequest;
import org.hkp.streams2.base.dto.user_group_privilege_assignment.delete.DeleteUserGroupPrivilegeAssignmentRequest;
import org.hkp.streams2.base.dto.user_group_privilege_assignment.search.SearchUserGroupPrivilegeAssignmentRequest;
import org.hkp.streams2.base.dto.user_group_privilege_assignment.update.UpdateUserGroupPrivilegeAssignmentRequest;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.response.ResponseWrapper;
import org.hkp.streams2.base.response.SystemResponseHelper;
import org.hkp.streams2.base.service.UserGroupPrivilegeAssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("internal-usr-mgmt-svc")
public class UserGroupPrivilegeAssignmentController {

    private final Logger logger = LogManager.getLogger(UserGroupPrivilegeAssignmentController.class);

    @Autowired
    private UserGroupPrivilegeAssignmentService userGroupPrivilegeAssignmentService;


    @PostMapping("/api/v1/external-svc/user-group-privilege-assignment")
    public ResponseEntity<ResponseWrapper> searchUserGroupPrivilegeAssignment(@RequestBody SearchUserGroupPrivilegeAssignmentRequest request){
        val result  = userGroupPrivilegeAssignmentService.searchQuery(request);
        return SystemResponseHelper.ok("Search UserGroupPrivilegeAssignment successfully", result);
    }

    @PostMapping("/api/v1/external-svc/user-group-privilege-assignment/create")
    public ResponseEntity<ResponseWrapper> createUserGroupPrivilegeAssignment(@RequestBody CreateUserGroupPrivilegeAssignmentRequest request,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType){
        val result = userGroupPrivilegeAssignmentService.createUserGroupPrivilegeAssignment(request, accId);
        return SystemResponseHelper.ok("Create UserGroupPrivilegeAssignment successfully", result);
    }

    @PostMapping("/api/v1/external-svc/user-group-privilege-assignment/{id}/update")
    public ResponseEntity<ResponseWrapper> updateUserGroupPrivilegeAssignment(@RequestBody UpdateUserGroupPrivilegeAssignmentRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType) throws SystemException {
        request.setId(id);
        val result = userGroupPrivilegeAssignmentService.updateUserGroupPrivilegeAssignment(request, accId);
        return SystemResponseHelper.ok("Update UserGroupPrivilegeAssignment successfully", result);
    }

    @PostMapping("/api/v1/external-svc/user-group-privilege-assignment/{id}/delete")
    public ResponseEntity<ResponseWrapper> deleteUserGroupPrivilegeAssignment(@RequestBody DeleteUserGroupPrivilegeAssignmentRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType) throws SystemException {
        request.setId(id);
        val result = userGroupPrivilegeAssignmentService.deleteUserGroupPrivilegeAssignment(request, accId);
        return SystemResponseHelper.ok("Delete UserGroupPrivilegeAssignment successfully", result);
    }
}