package org.hkp.streams2.base.controller;

import lombok.val;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dao.user.UserDao;
import org.hkp.streams2.base.dto.role.search.SearchRole;
import org.hkp.streams2.base.dto.user.ChangePasswordResponse;
import org.hkp.streams2.base.dto.user.create.CreateCorporateUserRequest;
import org.hkp.streams2.base.dto.user.create.CreateUserRequest;
import org.hkp.streams2.base.dto.user.delete.DeleteUserRequest;
import org.hkp.streams2.base.dto.user.search.ConfigTableResponse;
import org.hkp.streams2.base.dto.user.search.SearchUserListRequest;
import org.hkp.streams2.base.dto.user.search.SearchUsersRequest;
import org.hkp.streams2.base.dto.user.update.UpdateUserRequest;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.response.ResponseWrapper;
import org.hkp.streams2.base.response.SystemResponseHelper;
import org.hkp.streams2.base.service.RoleService;
import org.hkp.streams2.base.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;

@RestController
@RequestMapping("internal-usr-mgmt-svc")
public class UserController {

    private final Logger logger = LogManager.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    @Autowired
    private UserDao dao;

    @Autowired
    private RoleService roleService;


    @PostMapping("/api/v1/external-svc/user")
    public ResponseEntity<ResponseWrapper> searchUser(@RequestBody SearchUsersRequest request){
        val result  = userService.searchQuery(request);
        return SystemResponseHelper.ok("Search User successfully", result);
    }

    @PostMapping("/api/v1/external-svc/user/create")
    public ResponseEntity<ResponseWrapper> createUser(@RequestBody CreateUserRequest request,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType){
        val result = userService.createUser(request, accId);
        return SystemResponseHelper.ok("Create User successfully", result);
    }

    @PostMapping("/api/v1/external-svc/user/{id}/update")
    public ResponseEntity<ResponseWrapper> updateUser(@RequestBody UpdateUserRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType) throws SystemException {
        request.setId(id);
        val result = userService.updateUser(request, accId);
        return SystemResponseHelper.ok("Update User successfully", result);
    }

    @PostMapping("/api/v1/external-svc/user/{id}/delete")
    public ResponseEntity<ResponseWrapper> deleteUser(@RequestBody DeleteUserRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType) throws SystemException {
        request.setId(id);
        val result = userService.deleteUser(request, accId);
        return SystemResponseHelper.ok("Delete User successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/role/search-external/user-role-list")
    public ResponseEntity<ResponseWrapper> searchSelectRoleList(@RequestBody SearchRole request,
                                                                @RequestHeader(value="accUi") String accUi,
                                                                @RequestHeader(value="accId") String accId,
                                                                @RequestHeader(value="loginType") String loginType){
        request.setRoleType("E");
        val result  = roleService.searchSelectRoleList(request);
        return SystemResponseHelper.ok("Search External User Select Role List successfully", result);
    }

    @PostMapping(value = "/api/v1/external-svc/user/create-external-user",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ResponseWrapper> createExternalUser(@RequestPart("request") CreateCorporateUserRequest request,
                                                               @RequestPart(value = "file", required = false) MultipartFile file,
                                                               @RequestHeader(value="accUi") String accUi,
                                                      @RequestHeader(value="accId") String accId,
                                                      @RequestHeader(value="loginType") String loginType) throws SystemException {
        //校驗驗證 返回錯誤消息
        if(ObjectUtils.isEmpty(request)) throw new SystemException("no user", null);

        if (file != null && !userService.isCerFile(file)) {
            throw new SystemException("Invalid file type", "Only .cer files are allowed");
        }

        val validate = userService.validate(request, true, "Create");
        if(ObjectUtils.isNotEmpty(validate)) throw new SystemException("Invalid", validate);

        val result = userService.createCorporateUser(request,file, accId);
        return SystemResponseHelper.ok("Create User successfully", result);
    }

    @PostMapping(value = "/api/v1/external-svc/user/update-external-user",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ResponseWrapper> updateExternalUser(@RequestPart("request") CreateCorporateUserRequest request,
                                                              @RequestPart(value = "file", required = false) MultipartFile file,
                                                              @RequestHeader(value="accUi") String accUi,
                                                              @RequestHeader(value="accId") String accId,
                                                              @RequestHeader(value="loginType") String loginType) throws SystemException {
        //校驗驗證 返回錯誤消息
        if(ObjectUtils.isEmpty(request)) throw new SystemException("no user", null);

        if (file != null && !userService.isCerFile(file)) {
            throw new SystemException("Invalid file type", "Only .cer files are allowed");
        }

        boolean needUpdatePassword = request.getPassword() != null && !request.getPassword().trim().isEmpty();
        val validate = userService.validate(request, needUpdatePassword, "Update");

        if(ObjectUtils.isNotEmpty(validate)) throw new SystemException("Invalid", validate);

        val result = userService.updateCorporateUser(request,file, accId);
        return SystemResponseHelper.ok("Update User successfully", result);
    }

    @PostMapping("/api/v1/external-svc/user/user-managements")
    public ResponseEntity<ResponseWrapper> searchUserList(@RequestBody SearchUserListRequest request,
                                                          @RequestHeader(value="accUi") String accUi,
                                                          @RequestHeader(value="accId") String accId,
                                                          @RequestHeader(value="loginType") String loginType){
        val result  = userService.searchUserList(request);
        return SystemResponseHelper.ok("Search User List successfully", result);
    }

//    @PostMapping(path = "/api/v1/user-managements/user-counts")
//    public ResponseEntity<ResponseWrapper> getUserCounts(@RequestBody UserCountsRequest request,
//                                                         @RequestHeader(value="accUi") String accUi,
//                                                         @RequestHeader(value="accId") String accId,
//                                                         @RequestHeader(value="loginType") String loginType){
//        val result = userService.getUserCount(request.getCorpId());
//        return SystemResponseHelper.ok("Search User Counts successfully", result);
//    }

    @PostMapping(path = "/api/v1/user-managements/config")
    public ResponseEntity<ResponseWrapper> selectConfigTableDataByKeyAndType(@RequestBody ConfigTableResponse configTableResponse){
        val result = userService.selectConfigTableDataByKeyAndType(configTableResponse.getConfigKey(), configTableResponse.getConfigType());
        return SystemResponseHelper.ok("Search User Counts successfully", result);
    }

    @GetMapping(path = "/api/v1/user-managements/{id}")
    public ResponseEntity<ResponseWrapper> searchUserById(@PathVariable("id") Long id,
                                                          @RequestHeader(value="accUi") String accUi,
                                                          @RequestHeader(value="accId") String accId,
                                                          @RequestHeader(value="loginType") String loginType) throws SystemException {
        val result = userService.getCreateCorporateUserRequestById(id);
        if(ObjectUtils.isEmpty(result)) throw new SystemException(" get user info failed", null);

        return SystemResponseHelper.ok("Search User Counts successfully", result);

    }

    @PostMapping(path = "/api/v1/user-managements/delete")
    public ResponseEntity<ResponseWrapper> deleteUser(@RequestBody CreateCorporateUserRequest corporateUserResponse,
                                                      @RequestHeader(value="accUi") String accUi,
                                                      @RequestHeader(value="accId") String accId,
                                                      @RequestHeader(value="loginType") String loginType) throws SystemException {
        corporateUserResponse.setLoginId(accId);
        String validation = userService.deleteValidation(corporateUserResponse);

        if(StringUtils.isNotBlank(validation)) throw new SystemException(" get user info failed", validation);

        userService.deleteCorporateUser(corporateUserResponse, accId);
        return SystemResponseHelper.ok("Delete successful", null);
    }

    @PostMapping(path = "/api/v1/user-managements/change-password")
    public ResponseEntity<ResponseWrapper> changePassword(@RequestBody ChangePasswordResponse changePasswordResponse,
                                                          @RequestHeader(value="accUi") String accUi,
                                                          @RequestHeader(value="accId") String accId,
                                                          @RequestHeader(value="loginType") String loginType) throws SystemException {

        val passwordValidation = userService.changePasswordValidation(changePasswordResponse);
        if(ObjectUtils.isNotEmpty(passwordValidation)) throw new SystemException("Change Password failed", passwordValidation);


        userService.changePassword(changePasswordResponse.getNewPassword(), changePasswordResponse.getUserId(),accId);
        return SystemResponseHelper.ok("Change Password successful", null);
    }
}