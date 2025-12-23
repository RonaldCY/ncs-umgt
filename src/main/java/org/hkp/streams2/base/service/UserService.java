package org.hkp.streams2.base.service;

import lombok.val;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import com.fasterxml.uuid.Generators;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dao.config_table.ConfigTableDao;
import org.hkp.streams2.base.dao.password_history.PasswordHistoryDao;
import org.hkp.streams2.base.dao.staff_user_role.StaffUserRoleDao;
import org.hkp.streams2.base.dao.user.UserDao;
import org.hkp.streams2.base.dao.user_group.UserGroupDao;
import org.hkp.streams2.base.dao.user_group_assignment.UserGroupAssignmentDao;
import org.hkp.streams2.base.dao.user_role.UserRoleDao;
import org.hkp.streams2.base.dto.SearchResponse;
import org.hkp.streams2.base.dto.internal_pics_user.InternalUserPrivilege;
import org.hkp.streams2.base.dto.internal_pics_user.PrivilegeItem;
import org.hkp.streams2.base.dto.user.ChangePasswordResponse;
import org.hkp.streams2.base.dto.user.create.CreateCorporateUserRequest;
import org.hkp.streams2.base.dto.user.create.CreateUserRequest;
import org.hkp.streams2.base.dto.user.create.CreateUserResponse;
import org.hkp.streams2.base.dto.user.create.mapper.CreateUserMapper;
import org.hkp.streams2.base.dto.user.delete.DeleteUserRequest;
import org.hkp.streams2.base.dto.user.delete.DeleteUserResponse;
import org.hkp.streams2.base.dto.user.delete.mapper.DeleteUserMapper;
import org.hkp.streams2.base.dto.user.search.*;
import org.hkp.streams2.base.dto.user.search.mapper.SearchUserMapper;
import org.hkp.streams2.base.dto.user.update.UpdateUserRequest;
import org.hkp.streams2.base.dto.user.update.UpdateUserResponse;
import org.hkp.streams2.base.dto.user.update.mapper.UpdateUserMapper;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.ldap.LDAPAuthentication;
import org.hkp.streams2.base.model.*;
import org.hkp.streams2.base.s3.S3Util;
import org.hkp.streams2.base.util.UserPasswordEncoder;
import org.infinispan.client.hotrod.RemoteCacheManager;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
@Service
@Transactional(rollbackFor = Exception.class)
public class UserService {

    private final Logger logger = LogManager.getLogger(UserService.class);

    private static final String USER_S3_FOLDER = "External-User";

    public static final String Xdeliminator = "/";

    @Value("${ldap.connect}")
    private boolean ldapConnect;

    @Autowired
    private UserDao dao;

    @Autowired
    private PasswordHistoryDao passwordHistoryDao;

    @Autowired
    private UserGroupAssignmentDao userGroupAssignmentDao;

    @Autowired
    private UserGroupDao userGroupDao;

    @Autowired
    private ConfigTableDao configTableDao;

    @Autowired
    private UserRoleDao userRoleDao;

    @Autowired
    private StaffUserRoleDao staffUserRoleDao;

    @Autowired
    LDAPAuthentication authentication;

    @Autowired
    private S3Util s3Util;

    @Autowired
    private SysMailService sysMailService;

    @Autowired
    private RemoteCacheManager remoteCacheManager;

    private static final Integer maxLength = 7;
    private static final Integer minLength = 4;

    public SearchResponse<User> searchUserListForInternal(SearchUserListRequest request) {
        logger.info("search user List");

        val result = dao.findUsers(request);
        val count = dao.countSearchUser(request);

        logger.info("Done search user List");
        return new SearchResponse<>(result, count);
    }

    public SearchResponse<User> searchExternalUserList(SearchUserListRequest request, String accId) {
        logger.info("search user List");

        User user = dao.findActiveUserById(accId);
        request.setInstitutionId(user.getInstitutionId());

        val result = dao.findExternalUsers(request);
        val count = dao.countSearchExternalUser(request);

        logger.info("Done search user List");
        return new SearchResponse<>(result, count);
    }

    public SearchUserResponse searchQuery(SearchUsersRequest request) {
        logger.info("search user");

        val result = dao.findByCriteria(request.toMap());
        val count = dao.countByCriteria(request.toMap());

        val dtoList = result.stream().map(SearchUserMapper.INSTANCE::modelToResponse).collect(Collectors.toList());

        logger.info("Done search user");
        return new SearchUserResponse(dtoList, count);
    }

    public CreateUserResponse createUser(CreateUserRequest request, String userId) {
        logger.info("create user");

        User user = CreateUserMapper.INSTANCE.dtoToModel(request);
        dao.insert(user, userId);

        User updated = dao.findById(user.getId());

        logger.info("Done create user");
        return CreateUserMapper.INSTANCE.modelToResponse(updated);
    }

    public UpdateUserResponse updateUser(UpdateUserRequest request, String userId) throws SystemException {
        logger.info("update user");

        User user = UpdateUserMapper.INSTANCE.dtoToModel(request);
        dao.update(user, userId);

        User updated = dao.findById(request.getId());
        logger.info("Done update user");

        return UpdateUserMapper.INSTANCE.modelToResponse(updated);
    }

    public DeleteUserResponse deleteUser(DeleteUserRequest request, String userId) {
        logger.info("delete user");

        User user = DeleteUserMapper.INSTANCE.dtoToModel(request);
        dao.delete(user, userId);

        logger.info("Done delete user");
        return DeleteUserMapper.INSTANCE.modelToResponse(user);
    }

    public boolean isCerFile(MultipartFile file) {
        String fileName = file.getOriginalFilename();
        if (fileName == null) {
            return false;
        }
        return fileName.toLowerCase().endsWith(".cer");
    }

    public Map<String, List<String>> validate(CreateCorporateUserRequest corporateUserResponse, boolean needUpdatePassword, String action) {
        Map<String, List<String>> errorMap = new HashMap<>();

        if (needUpdatePassword && StringUtils.isBlank(corporateUserResponse.getPassword())) {
            errorMap.put("password", new ArrayList<>(List.of("Password is empty")));
        }
        if (StringUtils.isBlank(corporateUserResponse.getStaffName())) {
            errorMap.put("staffName", new ArrayList<>(List.of("Staff Name is empty")));
        }
        if (StringUtils.isBlank(corporateUserResponse.getEmail())) {
            errorMap.put("email", new ArrayList<>(List.of("Staff Email is empty")));
        }
//        if (StringUtils.isBlank(corporateUserResponse.getPhoneNumber())) {
//            errorMap.put("phoneNumber", new ArrayList<>(List.of("Staff Phone Number is empty")));
//        }
        if (StringUtils.isBlank(corporateUserResponse.getInstitutionId())) {
            errorMap.put("institutionId", new ArrayList<>(List.of("institution is empty")));
        }

//        if (corporateUserResponse.getUserGroup() == null || corporateUserResponse.getUserGroup().length == 0) {
//            errorMap.put("userGroupId", new ArrayList<>(List.of("User Group is empty")));
//        }

        if (!errorMap.isEmpty()) return errorMap;

        User u = dao.findById(corporateUserResponse.getId());

        // check formatter of email address
        ConfigTable emailConfigData = configTableDao.selectConfigTableDataByKeyAndType(
                Map.of(
                        "configKey", "VALIDATE_EMAIL",
                        "configType", "USER_MANAGEMENT_VALIDATE"
                ));

        if ("Create".equals(action)) {
            u = dao.findUserByEmail(corporateUserResponse.getEmail());
            if (u != null) {
                errorMap.put("email", new ArrayList<>(List.of("Email has been used, please use another Email")));
            }

            if (!validateEmail(corporateUserResponse.getEmail(), emailConfigData.getConfigValue())) {
                errorMap.put("email", new ArrayList<>(List.of("Email address is not valid, please input a valid email address")));
            }
        } else {
            u = dao.findUserByIdIgnoreCheckingDisableAndDelete(corporateUserResponse.getId());
        }

        boolean sameEmail = u != null && Objects.equals(corporateUserResponse.getEmail(), u.getEmail());
        if (!("Update".equals(action) && sameEmail)) {
            if (!validateEmail(corporateUserResponse.getEmail(), emailConfigData.getConfigValue())) {
                errorMap.put("email", new ArrayList<>(List.of("Email address is not valid, please input a valid email address")));
            }
        }

        // check formatter of phone number
        ConfigTable phoneNumberConfigData = configTableDao.selectConfigTableDataByKeyAndType(
                Map.of(
                        "configKey", "VALIDATE_PHONE_NUMBER",
                        "configType", "USER_MANAGEMENT_VALIDATE"
                ));

        boolean samePhoneNumber = u != null && Objects.equals(corporateUserResponse.getPhoneNumber(), u.getPhoneNumber());
        if (!("Update".equals(action) && samePhoneNumber)) {
            if (StringUtils.isNotBlank(corporateUserResponse.getPhoneNumber()) && !validatePhoneNumber(corporateUserResponse.getPhoneNumber(), phoneNumberConfigData.getConfigValue())) {
                errorMap.put("phoneNumber", new ArrayList<>(List.of(phoneNumberConfigData.getRemark1())));
            }
        }

        if (StringUtils.isNotBlank(corporateUserResponse.getPhoneNumber()) && corporateUserResponse.getPhoneNumber().length() > 8)
            errorMap.put("phoneNumber", new ArrayList<>(List.of("The maximum length of Phone Number is 8")));

        // check strong password
        ConfigTable passwordConfigData = configTableDao.selectConfigTableDataByKeyAndType(
                Map.of(
                        "configKey", "VALIDATE_PASSWORD",
                        "configType", "USER_MANAGEMENT_VALIDATE"
                ));

        if (needUpdatePassword && !validateStrongPassword(corporateUserResponse.getPassword(), passwordConfigData.getConfigValue())) {
            errorMap.put("password", new ArrayList<>(List.of(passwordConfigData.getRemark1())));
        }

//        val userCountResponse = getUserCount(corporateUserResponse.getCorpId());

//        MasterData masterData = masterDataDao.selectMasterDataByCode(corporateUserResponse.getCorpId());
//        if (ObjectUtils.isEmpty(ObjectUtils.isNotEmpty(masterData) && ObjectUtils.isNotEmpty(masterData.getUserAccountAllow()) && userCountResponse.getActiveUserCount() >= masterData.getUserAccountAllow())) {
//            errorMap.put("quota", new ArrayList<>(List.of("You cannot create new user now. Max quota of user: " + masterData.getUserAccountAllow())));
//        }

        if (!errorMap.isEmpty()) {
            return errorMap;
        } else return null;
    }

//    public void updateUserGroupAssignment(CreateCorporateUserRequest corporateUserResponse, String userId) {
//        List<UserGroupAssignment> userGroupAssignmentList = userGroupAssignmentDao.selectUserGroupAssignmentListByUserId(corporateUserResponse.getId());
//        ArrayList<String> repeatList = new ArrayList<>();
//        n:
//        for (int i = 0; i < userGroupAssignmentList.size(); i++) {
//            for (int j = 0; j < corporateUserResponse.getUserGroup().length; j++) {
//                if (corporateUserResponse.getUserGroup()[j].equals(String.valueOf(userGroupAssignmentList.get(i).getUserGroupId()))) {
//                    repeatList.add(corporateUserResponse.getUserGroup()[j]);
//                    continue n;
//                }
//            }
//            userGroupAssignmentDao.logicallyDeleteUserGroupAssignmentForInternal(Map.of(
//                    "userId", userGroupAssignmentList.get(i).getUserId(),
//                    "deleteBy", userId
//            ));
//        }
//
//        ArrayList<String> insertList = new ArrayList<>(Arrays.asList(corporateUserResponse.getUserGroup()));
//        insertList.removeAll(repeatList);
//
//        for (int i = 0; i < insertList.size(); i++) {
//            UserGroupAssignment userGroupAssignment = new UserGroupAssignment();
//            userGroupAssignment.setUserGroupId(Long.valueOf(insertList.get(i)));
//            userGroupAssignment.setUserId(corporateUserResponse.getId());
//            userGroupAssignmentDao.insert(userGroupAssignment, userId);
//        }
//    }

    public User updateCorporateUser(CreateCorporateUserRequest corporateUserResponse,MultipartFile file, String userId, String loginType) throws SystemException {
        User editedUser = dao.findUserByIdIgnoreCheckingDisableAndDelete(corporateUserResponse.getId());
//        User loginUser = userMapper.findUserByIdIgnoreCheckingDisableAndDelete(Integer.parseInt(userId));

        // save origin password before encode, for update into LDAP
        String encodedNewPassword = null;
        if (StringUtils.isNotBlank(corporateUserResponse.getPassword())) {
            encodedNewPassword = new UserPasswordEncoder().encode(corporateUserResponse.getPassword());
            corporateUserResponse.setPassword(encodedNewPassword);
            corporateUserResponse.setRequirePwdChange(corporateUserResponse.isRequirePwdChange());
            corporateUserResponse.setPwdChangeTime(LocalDateTime.now());
        } else {
            corporateUserResponse.setPassword(null);//dont need reset password
        }
        saveCerFileField(corporateUserResponse,file);
        if(ObjectUtils.isNotEmpty(corporateUserResponse) && ObjectUtils.isNotEmpty(file)) {
            editedUser.setUserCertS3Path(corporateUserResponse.getUserCertS3Path());
        }else if(StringUtils.isBlank(corporateUserResponse.getFileName())) editedUser.setUserCertS3Path(null);
        editedUser.setFileName(corporateUserResponse.getFileName());

        // prepare update object
        editedUser.setInstitutionId(corporateUserResponse.getInstitutionId());
        editedUser.setStaffName(corporateUserResponse.getStaffName());
        editedUser.setFax(corporateUserResponse.getFax());
        editedUser.setEmail(corporateUserResponse.getEmail());
        editedUser.setPhoneNumber(corporateUserResponse.getPhoneNumber());
        editedUser.setType(corporateUserResponse.getType());
        editedUser.setDisabled(corporateUserResponse.getDisabled());
        editedUser.setUserType(loginType);

        if (corporateUserResponse.getPassword() != null) {
            editedUser.setPassword(corporateUserResponse.getPassword());
            editedUser.setRequirePwdChange(corporateUserResponse.isRequirePwdChange());
            editedUser.setPwdChangeTime(corporateUserResponse.getPwdChangeTime());
        }

        dao.updateUser(editedUser, userId);

        if (corporateUserResponse.getPassword() != null) {
            insertPasswordHistory(editedUser.getId(), encodedNewPassword, userId);
        }
//        // add audit log
//        MasterData masterData = masterDataMapper.selectMasterDataByCode(corpId);
//        Date now = new Date();
//        StringBuffer sb = new StringBuffer();
//        sb.append("Name = ");
//        sb.append(loginUser.getStaffName());
//        sb.append(",Email = ");
//        sb.append(loginUser.getEmail());
//        sb.append(",Edited User = ");
//        sb.append(corporateUserResponse.getStaffName());
//        sb.append(" of bank " + masterData.getDescription());
//        String logDetails = sb.toString();
//
//        auditLogMapper.insertAuditLog(new AuditLog(now, String.valueOf(loginUser.getId()), loginUser.getStaffName(),
//                Constant.AUDIT_TYPE_DESCRIPTION_BNK_USER, Constant.AUDIT_ACTION_DESCRIPTION_EDIT, corporateUserResponse.getUserName(), logDetails));

//        if (corporateUserResponse.getPassword() != null) {
//            if (ldapConnect) {
//                // update this User in LDAP after the user has been successfully updated in our database
//                authentication.editUser(corporateUserResponse.getUserName(), password);
//            }

//            // add audit log
//            sb = new StringBuffer();
//            sb.append("Name = ");
//            sb.append(loginUser.getStaffName());
//            sb.append(",Email = ");
//            sb.append(loginUser.getEmail());
//            sb.append(",Edited User = ");
//            sb.append(corporateUserResponse.getStaffName());
//            sb.append(" of bank " + masterData.getDescription());
//            logDetails = sb.toString();
//
//            auditLogMapper.insertAuditLog(new AuditLog(now, String.valueOf(loginUser.getId()), loginUser.getStaffName(),
//                    Constant.AUDIT_TYPE_DESCRIPTION_BNK_USER, Constant.AUDIT_ACTION_DESCRIPTION_BNK_CHANGE_PASSWORD, corporateUserResponse.getUserName(), logDetails));
//        }

        syncUserRoleList(corporateUserResponse,userId);

        syncStaffUserRoleList(corporateUserResponse,userId);

//        updateUserGroupAssignment(corporateUserResponse, userId);
        return dao.findById(corporateUserResponse.getId());
    }

    /**
     * 同步用户角色列表
     * @param corporateUserResponse 用户响应对象，包含新的角色列表
     * @param userId 操作用户ID
     */
    public void syncUserRoleList(CreateCorporateUserRequest corporateUserResponse, String userId) {
        val userRoleIdList = userRoleDao.getUserRoleIdList(corporateUserResponse.getId());

        if (ObjectUtils.isNotEmpty(corporateUserResponse.getUserRoleList())) {
            List<Long> roleIdsToAdd = corporateUserResponse.getUserRoleList().stream()
                    .filter(roleId -> !userRoleIdList.contains(roleId))
                    .collect(Collectors.toList());

            if (CollectionUtils.isNotEmpty(roleIdsToAdd)) {
                createUserRoleList(roleIdsToAdd, corporateUserResponse.getId(), userId);
            }

            if (ObjectUtils.isNotEmpty(userRoleIdList)) {
                List<Long> roleIdsToDelete = userRoleIdList.stream()
                        .filter(roleId -> !corporateUserResponse.getUserRoleList().contains(roleId))
                        .collect(Collectors.toList());

                if (CollectionUtils.isNotEmpty(roleIdsToDelete)) {
                    userRoleDao.batchDelete(corporateUserResponse.getId(), roleIdsToDelete, userId);
                }
            }
        } else {
            if (ObjectUtils.isNotEmpty(userRoleIdList)) {
                userRoleDao.batchDelete(corporateUserResponse.getId(), userRoleIdList, userId);
            }
        }
    }

    public void syncStaffUserRoleList(CreateCorporateUserRequest corporateUserResponse, String userId) {
        val staffUserRole = staffUserRoleDao.getStaffUserRole(corporateUserResponse.getId());

        if (ObjectUtils.isNotEmpty(corporateUserResponse.getStaffUserRoleList())) {
            List<Long> roleIdsToAdd = corporateUserResponse.getStaffUserRoleList().stream()
                    .filter(roleId -> !staffUserRole.contains(roleId))
                    .collect(Collectors.toList());

            if (CollectionUtils.isNotEmpty(roleIdsToAdd)) {
                createStaffUserRoleList(roleIdsToAdd, corporateUserResponse.getId(), userId);
            }

            if (ObjectUtils.isNotEmpty(staffUserRole)) {
                List<Long> roleIdsToDelete = staffUserRole.stream()
                        .filter(roleId -> !corporateUserResponse.getStaffUserRoleList().contains(roleId))
                        .collect(Collectors.toList());

                if (CollectionUtils.isNotEmpty(roleIdsToDelete)) {
                    staffUserRoleDao.batchDelete(corporateUserResponse.getId(), roleIdsToDelete, userId);
                }
            }
        } else {
            if (ObjectUtils.isNotEmpty(staffUserRole)) {
                staffUserRoleDao.batchDelete(corporateUserResponse.getId(), staffUserRole, userId);
            }
        }
    }

    public CreateUserResponse createCorporateUser(CreateCorporateUserRequest corporateUserRequest,MultipartFile file, String userId,String loginType) {
        corporateUserRequest.encodePasswordAndSetChangeFlag();

        CreateUserRequest request = CreateUserMapper.INSTANCE.requestToModel(corporateUserRequest);
//   ?     User loginUser = userMapper.findUserByIdIgnoreCheckingDisableAndDelete(Integer.parseInt(userId));
        request.setDisabled(false);
        request.setUserType(loginType);

        saveCerFileField(corporateUserRequest,file);
        request.setUserCertS3Path(corporateUserRequest.getUserCertS3Path());

        CreateUserResponse createUserResponse = createUser(request, userId);

        if (ObjectUtils.isNotEmpty(createUserResponse)) {
            insertPasswordHistory(createUserResponse.getId(), corporateUserRequest.getPassword(), userId);

//            // add this new User into LDAP after the user has been successfully added into our database
//            if(ldapConnect) {
//                authentication.addUser(corporateUserRequest.getUserName(), password);
//            }

            // add audit log
//            Date now = new Date();
//            StringBuffer sb = new StringBuffer();
//            sb.append("Name = ");
//            sb.append(loginUser.getStaffName());
//            sb.append(",Email = ");
//            sb.append(loginUser.getEmail());
//            sb.append(",Created User = ");
//            sb.append(corporateUserRequest.getStaffName());
//            sb.append(" of bank " + masterData.getDescription());
//            String logDetails = sb.toString();
//
//            auditLogMapper.insertAuditLog(new AuditLog(now, String.valueOf(loginUser.getId()), loginUser.getStaffName(),
//                    Constant.AUDIT_TYPE_DESCRIPTION_BNK_USER, Constant.AUDIT_ACTION_DESCRIPTION_CREATE,
//                    corporateUserRequest.getUserName(), logDetails));

            corporateUserRequest.setId(createUserResponse.getId());
            createUserRoleList(corporateUserRequest.getUserRoleList(),corporateUserRequest.getId(),userId);

            if("Manager".equals(corporateUserRequest.getType())) {
                createStaffUserRoleList(corporateUserRequest.getStaffUserRoleList(), corporateUserRequest.getId(), userId);
            }

//            createUserGroupAssignment(corporateUserRequest, userId);
        }
        return createUserResponse;
    }

    public void saveCerFileField(CreateCorporateUserRequest corporateUserRequest,MultipartFile file){
        if (ObjectUtils.isNotEmpty(corporateUserRequest) && ObjectUtils.isNotEmpty(file)) {
            Long userMaxId = 0L;
            if(ObjectUtils.isEmpty(corporateUserRequest.getId())){
                userMaxId = dao.getUserMaxId();
            }else userMaxId = corporateUserRequest.getId();

            String s3Path = USER_S3_FOLDER + Xdeliminator + userMaxId + Xdeliminator + "user_cert.cer";
            logger.info("uploading {} to S3", s3Path);

            try {
                s3Util.uploadFileToS3(s3Path, file.getBytes());
            } catch (IOException e) {
                logger.error("Failed to upload file to S3: {}", s3Path, e);
                throw new RuntimeException(e);
            }

            corporateUserRequest.setUserCertS3Path(s3Path);
            corporateUserRequest.setFileName(file.getOriginalFilename());
        }
    }

    public void createUserRoleList(List<Long> roleIdList,Long userId, String accId) {
        if(ObjectUtils.isNotEmpty(roleIdList)) {
            List<UserRole> roleList = roleIdList.stream()
                    .map(roleId -> {
                        UserRole userRole = new UserRole();
                        userRole.setRoleId(roleId);
                        userRole.setUserId(userId);
                        return userRole;
                    })
                    .toList();
            userRoleDao.batchInsert(roleList, accId);
        }
    }

    public void createStaffUserRoleList(List<Long> roleIdList,Long userId, String accId) {
        if(ObjectUtils.isNotEmpty(roleIdList)) {
            List<StaffUserRole> roleList = roleIdList.stream()
                    .map(roleId -> {
                        StaffUserRole userRole = new StaffUserRole();
                        userRole.setRoleId(roleId);
                        userRole.setUserId(userId);
                        return userRole;
                    })
                    .toList();
            staffUserRoleDao.batchInsert(roleList, accId);
        }
    }

    public void insertPasswordHistory(Long userPkId, String encodedPassword, String userId) {
        PasswordHistory passwordHistory = new PasswordHistory();
        passwordHistory.setPassword(encodedPassword);
        passwordHistory.setUserPkId(userPkId);

        passwordHistoryDao.insert(passwordHistory, userId);
    }

    public UserCountResponse getUserCount(String corpId) {

        val userCountResult = dao.getUserCountsForInternal(corpId);

        val userCountResponse = new UserCountResponse();

        userCountResult.forEach((uc) -> {
            if (StringUtils.equals(uc.getType(), "Manager")) {
                userCountResponse.setActiveManagerCount(uc.getCount());
            } else if (StringUtils.equals(uc.getType(), "User")) {
                userCountResponse.setActiveUserCount(uc.getCount());
            }
        });

        return userCountResponse;
    }

    public ConfigTable selectConfigTableDataByKeyAndType(String configKey, String configType) {
        return configTableDao.selectConfigTableDataByKeyAndType(Map.of(
                "configKey", configKey,
                "configType", configType
        ));
    }

    public CreateCorporateUserRequest getCreateCorporateUserRequestById(Long id) {
        CreateCorporateUserRequest corporateUserRequest = new CreateCorporateUserRequest();

        User user = dao.findById(id);
        if (ObjectUtils.isNotEmpty(user)) {
            BeanUtils.copyProperties(user, corporateUserRequest);
            corporateUserRequest.setUserRoleList(userRoleDao.getUserRoleIdList(user.getId()));

            if("Manager".equals(user.getType())) corporateUserRequest.setStaffUserRoleList(staffUserRoleDao.getStaffUserRole(user.getId()));
            return corporateUserRequest;
        }
        return null;
    }

    public String deleteValidation(CreateCorporateUserRequest corporateUserResponse) {
        if (corporateUserResponse == null) {
            return "no user";
        }

//        User editedUser = dao.findUserByIdIgnoreCheckingDisableAndDelete(corporateUserResponse.getId());
//        if (editedUser != null && !corporateUserResponse.getCorpId().equals(editedUser.getCorpId())) {
//            return "You do not have the right to update this user.";
//        }
        return null;
    }

    public void deleteCorporateUser(CreateCorporateUserRequest corporateUserResponse, String userId, String loginType) {
        val editedUser = dao.findUserByIdIgnoreCheckingDisableAndDelete(corporateUserResponse.getId());
        editedUser.setUserType(loginType);
        dao.deleteUser(editedUser, userId);

        val userRoleIdList = userRoleDao.getUserRoleIdList(corporateUserResponse.getId());
        val staffUserRoleList = staffUserRoleDao.getStaffUserRole(corporateUserResponse.getId());

        userRoleDao.batchDelete(corporateUserResponse.getId(),userRoleIdList,userId);

        staffUserRoleDao.batchDelete(corporateUserResponse.getId(),staffUserRoleList,userId);

//        User loginUser = dao.findUserByIdIgnoreCheckingDisableAndDelete(Long.valueOf(userId));
//            if (result.getStatusCodeValue() == 200) {
//                MasterData masterData = masterDataMapper.selectMasterDataByCode(corpId);
//                Date now = new Date();
//                StringBuffer sb = new StringBuffer();
//                sb.append("Name = ");
//                sb.append(loginUser.getStaffName());
//                sb.append(", Email = ");
//                sb.append(loginUser.getEmail());
//                sb.append(", Disabled user: ");
//                sb.append(editedUser.getStaffName());
//                sb.append(" of bank " + masterData.getDescription());
//                String logDetails = sb.toString();
//
//                auditLogMapper.insertAuditLog(new AuditLog(now, String.valueOf(loginUser.getId()), loginUser.getStaffName(),
//                        Constant.AUDIT_TYPE_DESCRIPTION_BNK_USER, Constant.AUDIT_ACTION_DESCRIPTION_DISABLE, editedUser.getUserName(), logDetails));
//

    }

    public Map<String, List<String>> changePasswordValidation(ChangePasswordResponse request) {
        User user = dao.findUserByIdIgnoreCheckingDisableAndDelete(request.getUserId());

        Map<String, List<String>> errorMap = new HashMap<>();
        if (StringUtils.isBlank(request.getOldPassword())) {
            errorMap.put("oldPassword", new ArrayList<>(List.of("Current password is empty")));
        }

        if (StringUtils.isBlank(request.getNewPassword())) {
            errorMap.put("newPassword", new ArrayList<>(List.of("New password is empty")));
        }

        if (ObjectUtils.isNotEmpty(errorMap)) {
            return errorMap;
        }

        String encodedOldPassword = new UserPasswordEncoder().encode(request.getOldPassword());
        String encodedNewPassword = new UserPasswordEncoder().encode(request.getNewPassword());

        if (encodedOldPassword.equals(encodedNewPassword)) {
            errorMap.put("oldPassword", new ArrayList<>(List.of("Current password and new password cannot be same")));
            errorMap.put("newPassword", new ArrayList<>(List.of("Current password and new password cannot be same")));
        }

        if (!request.getNewPassword().equals(request.getNewPasswordReType())) {
            errorMap.put("newPassword", new ArrayList<>(List.of("Password and re-type password are not same")));
            errorMap.put("newPasswordReType", new ArrayList<>(List.of("Password and re-type password are not same")));
        }

        val passwordConfigData = configTableDao.selectConfigTableDataByKeyAndType(Map.of(
                "configKey", "VALIDATE_PASSWORD",
                "configType", "USER_MANAGEMENT_VALIDATE"
        ));

        if (!validateStrongPassword(request.getNewPassword(), passwordConfigData.getConfigValue())) {
            errorMap.put("newPassword", new ArrayList<>(Collections.singletonList(passwordConfigData.getRemark1())));
        }

        if (request.getNewPassword().trim().length() < 8) {
            errorMap.put("newPassword", new ArrayList<>(List.of("At least 8 characters")));
        }

        if (!encodedOldPassword.equals(user.getPassword())) {
            errorMap.put("oldPassword", new ArrayList<>(List.of("Current password does not match")));
        }

        if (existInPasswordHistory(encodedNewPassword, user)) {
            errorMap.put("newPassword", new ArrayList<String>(Arrays.asList("Cannot change to the previous passwords")));
        }

        return errorMap;
    }

    public boolean existInPasswordHistory(String encodedNewPassword, User user) {
        ConfigTable configTableData = configTableDao.selectConfigTableDataByKeyAndType(Map.of(
                "configKey", "NUMBER_OF_PASSWORD_HISTORY_REMEMBERED",
                "configType", "PASSWORD_POLICY"
        ));

        boolean isRepeatPassword = false;
        if (configTableData.getConfigValue() != null) {
            List<PasswordHistory> passwordHistoryList = passwordHistoryDao.selectPasswordHistoryById(Map.of(
                    "id", user.getId(),
                    "limit", Integer.parseInt(configTableData.getConfigValue())
            ));

            for (PasswordHistory passwordHistory : passwordHistoryList) {
                if (encodedNewPassword.equals(passwordHistory.getPassword())) {
                    isRepeatPassword = true;
                    break;
                }
            }
        }

        return isRepeatPassword;
    }

    public void changePassword(String newPassword, Long id, String userId,String loginType) throws SystemException {
        User user = dao.findUserByIdIgnoreCheckingDisableAndDelete(id);

        String encodedNewPassword = new UserPasswordEncoder().encode(newPassword);

        //Change password
        user.setPassword(encodedNewPassword);
        user.setRequirePwdChange(false);
        user.setUpdateBy(String.valueOf(user.getId()));
        user.setUserType(loginType);
        //int requirePwdChange = user.getRequirePwdChange();
        user.setPwdChangeTime(LocalDateTime.now());
        dao.updateUser(user, userId);

        insertPasswordHistory(id, encodedNewPassword, userId);

        // update this User in LDAP after the user has been successfully updated in our database
//            if(ldapConnect) {
////                LDAPAuthentication authentication = new LDAPAuthentication();
//                authentication.editUser(user.getUserName(), newPassword);
//            }
//            // add audit log
//            MasterData masterData = masterDataMapper.selectMasterDataByCode(user.getCorpId());
//            Date now = new Date();
//            StringBuffer sb = new StringBuffer();
//            sb.append("Name = ");
//            sb.append(user.getStaffName());
//            sb.append(", Email = ");
//            sb.append(user.getEmail());
//            sb.append(", Bank = ");
//            sb.append(masterData.getDescription());
//            sb.append(", changed password");
//            String logDetails = sb.toString();
//
//            auditLogMapper.insertAuditLog(new AuditLog(now, String.valueOf(user.getId()), user.getStaffName(),
//                    Constant.AUDIT_TYPE_DESCRIPTION_BNK_USER, Constant.AUDIT_ACTION_DESCRIPTION_CHANGE_PASSWORD, "", logDetails));
//
//
//            return ResponseEntity.ok(new ResponseWrapper(true, 200, "Change Password successful"));


    }


    /**
     * must contain number, symbol, upper case and lower case
     * And password length must >= 8 && <= 30
     *
     * @param password
     * @return true: met the requirements
     */
    public boolean validateStrongPassword(String password, String regex) {
        String[] regArray = regex.split("&&");

        if (regArray.length != 4) {
            return false;
        }

        //number
        String REG_NUMBER = regArray[0];
        //lower case
        String REG_UPPERCASE = regArray[1];
        //upper case
        String REG_LOWERCASE = regArray[2];
        //symbol(~!@#$%^&*()_+|<>,.?/:;'[]{}\)
        String REG_SYMBOL = regArray[3];


        //length of password must >=8 && <= 30
        if (password == null || password.length() < 8 || password.length() > 30) return false;

        int i = 0;

        if (password.matches(REG_NUMBER)) i++;
        if (password.matches(REG_LOWERCASE)) i++;
        if (password.matches(REG_UPPERCASE)) i++;
        if (password.matches(REG_SYMBOL)) i++;

        if (i < 4) return false;

        return true;
    }

    // return false when no match
    public boolean validateEmail(String email, String regex) {
        //Regular Expression
        //Compile regular expression to get the pattern
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    // return false when no match
    public boolean validatePhoneNumber(String phoneNumber, String regex) {
        //Regular Expression
        //Compile regular expression to get the pattern
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(phoneNumber);
        return matcher.matches();
    }

    public User findActiveUserByEmail(String email){
        return dao.findActiveUserByEmail(email);
    }

    public User findActiveUserById(String userId){
        return dao.findActiveUserById(userId);
    }

    public LocalDateTime getCurrentTime(){
        return dao.getCurrentTime();
    }

    public void sendOneTimePassword(User user){
        sysMailService.sendOtpForInternalNonPics(user.getId(), user.getEmail());
    }

    public void updateFailedLoginAttempts(Long userId, Boolean locked){
        dao.updateFailedLoginAttempts(userId, locked);
    }

    public Map<String, PrivilegeItem> findUserPrivilegesByAccId(Long accid){
        Map<String, PrivilegeItem> privilegesMap = new HashMap<>();

        List<ExternalUserPrivilege> userPrivilegeList = dao.getUserPrivilegeByAccId(accid);

        for (ExternalUserPrivilege privilege: userPrivilegeList) {
            PrivilegeItem privilegeItem = new PrivilegeItem();
            privilegeItem.setCanCreate(privilege.isCanCreate());
            privilegeItem.setCanDelete(privilege.isCanCreate());
            privilegeItem.setCanView(privilege.isCanView());
            privilegeItem.setCanEdit(privilege.isCanEdit());

            privilegesMap.put(privilege.getFunctionCode(), privilegeItem);
        }
        return privilegesMap;
    }
    public User findByEmail(String email){
        return dao.findByEmail(email);
    }

    public Pair<String, String> generateSessionId(){
        val remoteCache = remoteCacheManager.getCache("user-session");

        val processSessionId = generateNewSessionId();
        val captchaWord = getWordForCaptcha();
        remoteCache.put(processSessionId, captchaWord, 5, TimeUnit.MINUTES);
        return Pair.of(processSessionId, captchaWord);
    }

    private String generateNewSessionId(){
        String newId = Generators.timeBasedEpochGenerator().generate().toString();
        return newId;
    }

    private String getWordForCaptcha(){
        SecureRandom random = new SecureRandom();

        int randomInt = 0;
        int range = minLength;
        randomInt = random.nextInt(range);

        int wordLength = maxLength - randomInt;

        return getWordForCaptcha(wordLength);
    }

    private String getWordForCaptcha(int wordLength){
        char[] alphabet = "abcdefghijklmnopqrstuvwxyz".toCharArray();

        StringBuilder word = new StringBuilder();

        for (int i = 0; i < wordLength; i++) {
            SecureRandom random = new SecureRandom();
            int randomInt;
            randomInt = random.nextInt(26);
            char character = alphabet[randomInt];
            word.append(character);
            logger.debug("loop: " + String.valueOf(i));
            logger.debug("password_index: " + String.valueOf(randomInt));
            logger.debug("charater: " + character);
        }

        return String.valueOf(word);
    }
}