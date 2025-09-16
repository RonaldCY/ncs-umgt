package org.hkp.streams2.base.controller;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dto.user_group_assignment.create.CreateUserGroupAssignmentRequest;
import org.hkp.streams2.base.dto.user_group_assignment.delete.DeleteUserGroupAssignmentRequest;
import org.hkp.streams2.base.dto.user_group_assignment.search.SearchUserGroupAssignmentRequest;
import org.hkp.streams2.base.dto.user_group_assignment.update.UpdateUserGroupAssignmentRequest;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.response.ResponseWrapper;
import org.hkp.streams2.base.response.SystemResponseHelper;
import org.hkp.streams2.base.service.UserGroupAssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("internal-usr-mgmt-svc")
public class UserGroupAssignmentController {

    private final Logger logger = LogManager.getLogger(UserGroupAssignmentController.class);

    @Autowired
    private UserGroupAssignmentService userGroupAssignmentService;


    @PostMapping("/api/v1/external-svc/user-group-assignment")
    public ResponseEntity<ResponseWrapper> searchUserGroupAssignment(@RequestBody SearchUserGroupAssignmentRequest request){
        val result  = userGroupAssignmentService.searchQuery(request);
        return SystemResponseHelper.ok("Search UserGroupAssignment successfully", result);
    }

    @PostMapping("/api/v1/external-svc/user-group-assignment/create")
    public ResponseEntity<ResponseWrapper> createUserGroupAssignment(@RequestBody CreateUserGroupAssignmentRequest request,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType){
        val result = userGroupAssignmentService.createUserGroupAssignment(request, accId);
        return SystemResponseHelper.ok("Create UserGroupAssignment successfully", result);
    }

    @PostMapping("/api/v1/external-svc/user-group-assignment/{id}/update")
    public ResponseEntity<ResponseWrapper> updateUserGroupAssignment(@RequestBody UpdateUserGroupAssignmentRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType) throws SystemException {
        request.setId(id);
        val result = userGroupAssignmentService.updateUserGroupAssignment(request, accId);
        return SystemResponseHelper.ok("Update UserGroupAssignment successfully", result);
    }

    @PostMapping("/api/v1/external-svc/user-group-assignment/{id}/delete")
    public ResponseEntity<ResponseWrapper> deleteUserGroupAssignment(@RequestBody DeleteUserGroupAssignmentRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType) throws SystemException {
        request.setId(id);
        val result = userGroupAssignmentService.deleteUserGroupAssignment(request, accId);
        return SystemResponseHelper.ok("Delete UserGroupAssignment successfully", result);
    }
}