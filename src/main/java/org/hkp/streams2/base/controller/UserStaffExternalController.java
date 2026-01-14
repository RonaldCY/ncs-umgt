package org.hkp.streams2.base.controller;

import lombok.val;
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
import org.hkp.streams2.base.service.StaffUserRoleService;
import org.hkp.streams2.base.service.Streams2OrgService;
import org.hkp.streams2.base.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("external-usr-mgmt-svc")
public class UserStaffExternalController {

    private final Logger logger = LogManager.getLogger(UserStaffExternalController.class);

    @Autowired
    private UserService userService;

    @Autowired
    private UserDao dao;

    @Autowired
    private RoleService roleService;

    @Autowired
    private Streams2OrgService streams2OrgService;
    @Autowired
    private StaffUserRoleService staffUserRoleService;
    @GetMapping("/api/v1/external-svc/streams2-org/industry-category/map")
    public ResponseEntity<ResponseWrapper> getBankMap(@RequestHeader(value="accUi") String accUi,
                                                      @RequestHeader(value="accId") String accId){
        val result = streams2OrgService.getIndustryCategoryMap();
        return SystemResponseHelper.ok("Search Industry Category successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/role/search-external/user-role-list")
    public ResponseEntity<ResponseWrapper> searchSelectRoleList(@RequestBody SearchRole request,
                                                                @RequestHeader(value="accUi") String accUi,
                                                                @RequestHeader(value="accId") String accId,
                                                                @RequestHeader(value="loginType") String loginType
    ){
        request.setRoleType("E");
        val result  = roleService.searchSelectRoleList(request,accId,loginType);
        return SystemResponseHelper.ok("Search External User Select Role List successfully", result);
    }

    @PostMapping(value = "/api/v1/external-svc/user/create-external-user",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ResponseWrapper> createExternalUser(@ModelAttribute CreateCorporateUserRequest request,
                                                              @RequestHeader(value="accUi") String accUi,
                                                              @RequestHeader(value="accId") String accId,
                                                              @RequestHeader(value="loginType") String loginType) throws SystemException {
        //校驗驗證 返回錯誤消息
        if(ObjectUtils.isEmpty(request)) throw new SystemException("no user", null);

        if (request.getFile() != null && !userService.isCerFile(request.getFile())) {
            throw new SystemException("Invalid file type", "Only .cer files are allowed");
        }

        val validate = userService.validate(request, true, "Create");
        if(ObjectUtils.isNotEmpty(validate)) return ResponseEntity.status(530).body(new ResponseWrapper("Invalid", validate));;
//        throw new SystemException("Invalid", validate);


        val result = userService.createCorporateUser(request,request.getFile(), accId,loginType);
        return SystemResponseHelper.ok("Create User successfully", result);
    }

    @PostMapping(value = "/api/v1/external-svc/user/update-external-user",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ResponseWrapper> updateExternalUser(@ModelAttribute CreateCorporateUserRequest request,
                                                              @RequestHeader(value="accUi") String accUi,
                                                              @RequestHeader(value="accId") String accId,
                                                              @RequestHeader(value="loginType") String loginType
    ) throws SystemException {
        //校驗驗證 返回錯誤消息
        if(ObjectUtils.isEmpty(request)) throw new SystemException("no user", null);

        if (request.getFile() != null && !userService.isCerFile(request.getFile())) {
            throw new SystemException("Invalid file type", "Only .cer files are allowed");
        }

        boolean needUpdatePassword = request.getPassword() != null && !request.getPassword().trim().isEmpty();
        val validate = userService.validate(request, needUpdatePassword, "Update");

        if(ObjectUtils.isNotEmpty(validate)) throw new SystemException("Invalid", validate);

        val result = userService.updateCorporateUser(request,request.getFile(), accId,loginType);
        return SystemResponseHelper.ok("Update User successfully", result);
    }

    @PostMapping("/api/v1/external-svc/user/user-managements")
    public ResponseEntity<ResponseWrapper> searchUserList(@RequestBody SearchUserListRequest request,
                                                          @RequestHeader(value="accUi") String accUi,
                                                          @RequestHeader(value="accId") String accId
                                                        , @RequestHeader(value="loginType") String loginType
    ){
        val result  = userService.searchExternalUserList(request, accId,loginType);
        return SystemResponseHelper.ok("Search User List successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/role/search-role-list")
    public ResponseEntity<ResponseWrapper> searchRoleList(@RequestBody SearchRole request,
                                                          @RequestHeader(value="accUi") String accUi,
                                                          @RequestHeader(value="accId") String accId,
                                                          @RequestHeader(value="loginType") String loginType
    ){
        val result  = roleService.searchRoleList(request,accId,loginType);
        return SystemResponseHelper.ok("Search Role List successfully", result);
    }
    @PostMapping(path = "/api/v1/user-managements/config")
    public ResponseEntity<ResponseWrapper> selectConfigTableDataByKeyAndType(@RequestBody ConfigTableResponse configTableResponse){
        val result = userService.selectConfigTableDataByKeyAndType(configTableResponse.getConfigKey(), configTableResponse.getConfigType());
        return SystemResponseHelper.ok("Search User Counts successfully", result);
    }

    @GetMapping(path = "/api/v1/user-managements/{id}")
    public ResponseEntity<ResponseWrapper> searchUserById(@PathVariable("id") Long id,
                                                          @RequestHeader(value="accUi") String accUi,
                                                          @RequestHeader(value="accId") String accId
            ,@RequestHeader(value="loginType") String loginType
    ) throws SystemException {
        val result = userService.getCreateCorporateUserRequestById(id,accId,loginType);
        if(ObjectUtils.isEmpty(result)) throw new SystemException(" get user info failed", null);

        return SystemResponseHelper.ok("Search User Counts successfully", result);

    }

    @PostMapping(path = "/api/v1/user-managements/delete")
    public ResponseEntity<ResponseWrapper> deleteUser(@RequestBody CreateCorporateUserRequest corporateUserResponse,
                                                      @RequestHeader(value="accUi") String accUi,
                                                      @RequestHeader(value="accId") String accId,
                                                      @RequestHeader(value="loginType") String loginType
    ) throws SystemException {
        corporateUserResponse.setLoginId(accId);
        String validation = userService.deleteValidation(corporateUserResponse);

        if(StringUtils.isNotBlank(validation)) throw new SystemException(" get user info failed", validation);

        userService.deleteCorporateUser(corporateUserResponse, accId,loginType);
        return SystemResponseHelper.ok("Delete successful", null);
    }

    @PostMapping(path = "/api/v1/user-managements/change-password")
    public ResponseEntity<ResponseWrapper> changePassword(@RequestBody ChangePasswordResponse changePasswordResponse,
                                                          @RequestHeader(value="accUi") String accUi,
                                                          @RequestHeader(value="accId") String accId,
                                                          @RequestHeader(value="loginType") String loginType) throws SystemException {

        val passwordValidation = userService.changePasswordValidation(changePasswordResponse);
        if(ObjectUtils.isNotEmpty(passwordValidation)) throw new SystemException("Change Password failed", passwordValidation);


        userService.changePassword(changePasswordResponse.getNewPassword(), changePasswordResponse.getUserId(),accId,loginType);
        return SystemResponseHelper.ok("Change Password successful", null);
    }

    @PostMapping("/api/v1/user-management-svc/role/search-external/staff-role-list")
    public ResponseEntity<ResponseWrapper> searchSelectStaffRoleList(@RequestBody SearchRole request,
                                                                    @RequestHeader(value="accUi") String accUi,
                                                                    @RequestHeader(value="accId") String accId,
                                                                    @RequestHeader(value="accName") String accName,
                                                                    @RequestHeader(value="loginType") String loginType){
        val result  = staffUserRoleService.searchStaffSelectRoleList(request,accId,loginType);
        return SystemResponseHelper.ok("Search External Staff User Select Role List successfully", result);
    }
}