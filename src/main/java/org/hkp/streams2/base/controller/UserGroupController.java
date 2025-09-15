package org.hkp.streams2.base.controller;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dto.user_group.create.CreateUserGroupRequest;
import org.hkp.streams2.base.dto.user_group.delete.DeleteUserGroupRequest;
import org.hkp.streams2.base.dto.user_group.search.SearchUserGroupRequest;
import org.hkp.streams2.base.dto.user_group.update.UpdateUserGroupRequest;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.response.ResponseWrapper;
import org.hkp.streams2.base.response.SystemResponseHelper;
import org.hkp.streams2.base.service.UserGroupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("internal-usr-mgmt-svc")
public class UserGroupController {

    private final Logger logger = LogManager.getLogger(UserGroupController.class);

    @Autowired
    private UserGroupService userGroupService;


    @PostMapping("/api/v1/external-svc/user-group")
    public ResponseEntity<ResponseWrapper> searchUserGroup(@RequestBody SearchUserGroupRequest request){
        val result  = userGroupService.searchQuery(request);
        return SystemResponseHelper.ok("Search UserGroup successfully", result);
    }

    @PostMapping("/api/v1/external-svc/user-group/create")
    public ResponseEntity<ResponseWrapper> createUserGroup(@RequestBody CreateUserGroupRequest request,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType){
        val result = userGroupService.createUserGroup(request, accId);
        return SystemResponseHelper.ok("Create UserGroup successfully", result);
    }

    @PostMapping("/api/v1/external-svc/user-group/{id}/update")
    public ResponseEntity<ResponseWrapper> updateUserGroup(@RequestBody UpdateUserGroupRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType) throws SystemException {
        request.setId(id);
        val result = userGroupService.updateUserGroup(request, accId);
        return SystemResponseHelper.ok("Update UserGroup successfully", result);
    }

    @PostMapping("/api/v1/external-svc/user-group/{id}/delete")
    public ResponseEntity<ResponseWrapper> deleteUserGroup(@RequestBody DeleteUserGroupRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType) throws SystemException {
        request.setId(id);
        val result = userGroupService.deleteUserGroup(request, accId);
        return SystemResponseHelper.ok("Delete UserGroup successfully", result);
    }

    @GetMapping(path = "/api/v1/user-managements/user-group")
    public ResponseEntity<ResponseWrapper> getUserGroupsForCorpUser(@RequestHeader(value="accUi") String accUi,
                                                                    @RequestHeader(value="accId") String accId,
                                                                    @RequestHeader(value="loginType") String loginType) {
        val result = userGroupService.getUserGroups("E", true);
        return SystemResponseHelper.ok("Load UserGroup successfully", result);
    }
}