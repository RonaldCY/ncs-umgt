package org.hkp.streams2.base.service;

import lombok.val;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dao.internal_no_pics_user.InternalNoPicsUserDao;
import org.hkp.streams2.base.dao.internal_pics_user.InternalPicsUserDao;
import org.hkp.streams2.base.dao.no_pics_user_role.NoPicsUserRoleDao;
import org.hkp.streams2.base.dao.pics_fda_posting.InternalUserDao;
import org.hkp.streams2.base.dto.internal_pics_user.InternalUserPrivilege;
import org.hkp.streams2.base.dao.pics_user_role.PicsUserRoleDao;
import org.hkp.streams2.base.dao.role.RoleDao;
import org.hkp.streams2.base.dto.SearchResponse;
import org.hkp.streams2.base.dto.internal_pics_user.PrivilegeItem;
import org.hkp.streams2.base.dto.internal_pics_user.create.CreateInternalPicsUserRequest;
import org.hkp.streams2.base.dto.internal_pics_user.create.CreateInternalPicsUserResponse;
import org.hkp.streams2.base.dto.internal_pics_user.create.CreateUserProfile;
import org.hkp.streams2.base.dto.internal_pics_user.create.CreateUserProfileReq;
import org.hkp.streams2.base.dto.internal_pics_user.create.mapper.CreateInternalPicsUserMapper;
import org.hkp.streams2.base.dto.internal_pics_user.delete.DeleteInternalPicsUserRequest;
import org.hkp.streams2.base.dto.internal_pics_user.delete.DeleteInternalPicsUserResponse;
import org.hkp.streams2.base.dto.internal_pics_user.delete.mapper.DeleteInternalPicsUserMapper;
import org.hkp.streams2.base.dto.internal_pics_user.search.*;
import org.hkp.streams2.base.dto.internal_pics_user.search.mapper.SearchInternalPicsUserMapper;
import org.hkp.streams2.base.dto.internal_pics_user.update.UpdCaseRefReq;
import org.hkp.streams2.base.dto.internal_pics_user.update.UpdateInternalPicsUserRequest;
import org.hkp.streams2.base.dto.internal_pics_user.update.UpdateInternalPicsUserResponse;
import org.hkp.streams2.base.dto.internal_pics_user.update.mapper.UpdateInternalPicsUserMapper;
import org.hkp.streams2.base.dto.user.create.mapper.CreateUserMapper;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.model.InternalPicsUser;
import org.hkp.streams2.base.model.PicsUserRole;
import org.hkp.streams2.base.util.Constant;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional(rollbackFor = Exception.class)
public class InternalPicsUserService {

    private final Logger logger = LogManager.getLogger(InternalPicsUserService.class);

    @Autowired
    private InternalPicsUserDao dao;

    @Autowired
    private PicsUserRoleDao picsUserRoleDao;

    @Autowired
    private NoPicsUserRoleDao noPicsUserRoleDao;

    @Autowired
    private InternalNoPicsUserDao internalNoPicsUserDao;

    @Autowired
    private RoleDao roleDao;

    @Autowired
    private InternalUserDao internalUserDao;

    public SearchInternalPicsUserResponse searchQuery(SearchInternalPicsUserRequest request) {
        logger.info("search internalPicsUser");

        val result = dao.findByCriteria(request.toMap());
        val count = dao.countByCriteria(request.toMap());

        val dtoList = result.stream().map(SearchInternalPicsUserMapper.INSTANCE::modelToResponse).collect(Collectors.toList());

        logger.info("Done search internalPicsUser");
        return new SearchInternalPicsUserResponse(dtoList, count);
    }

    public CreateInternalPicsUserResponse createInternalPicsUser(CreateInternalPicsUserRequest request, String userId) {
        logger.info("create internalPicsUser");

        InternalPicsUser internalPicsUser = CreateInternalPicsUserMapper.INSTANCE.dtoToModel(request);
        dao.insert(internalPicsUser, userId);

        InternalPicsUser updated = dao.findById(internalPicsUser.getId());

        logger.info("Done create internalPicsUser");
        return CreateInternalPicsUserMapper.INSTANCE.modelToResponse(updated);
    }

    public UpdateInternalPicsUserResponse updateInternalPicsUser(UpdateInternalPicsUserRequest request, String userId) throws SystemException {
        logger.info("update internalPicsUser");

        InternalPicsUser internalPicsUser = UpdateInternalPicsUserMapper.INSTANCE.dtoToModel(request);
        dao.update(internalPicsUser, userId);

        InternalPicsUser updated = dao.findById(request.getId());
        logger.info("Done update internalPicsUser");

        return UpdateInternalPicsUserMapper.INSTANCE.modelToResponse(updated);
    }

    public DeleteInternalPicsUserResponse deleteInternalPicsUser(DeleteInternalPicsUserRequest request, String userId) {
        logger.info("delete internalPicsUser");

        InternalPicsUser internalPicsUser = DeleteInternalPicsUserMapper.INSTANCE.dtoToModel(request);
        dao.delete(internalPicsUser, userId);

        logger.info("Done delete internalPicsUser");
        return DeleteInternalPicsUserMapper.INSTANCE.modelToResponse(internalPicsUser);
    }

    public SearchResponse<SrchAllUserResult> fetchAllUsers(SearchUserRequest request) {
        logger.info("search internal User");

        val result = dao.fetchAllUsers(request);
        val count = dao.countFetchAllUsers(request);

        logger.info("Done search internal User");
        return new SearchResponse<SrchAllUserResult>(result, count);
    }

    public String createUserProfile(CreateUserProfileReq request, String userId) {
        if (request == null || request.getUserInfo() == null || StringUtils.isEmpty(userId)) {
            logger.info("Invalid request: missing user info");
            return "Invalid request: missing user info";
        }

        InternalPicsUser internalPicsUser = dao.insert(CreateUserMapper.INSTANCE.modelToResponse(request.getUserInfo()), userId);

        if (!CollectionUtils.isEmpty(request.getRoleIdList())) {
            logger.info("add internalPicsUser role");
            request.getUserInfo().setInternalPicsUserId(internalPicsUser.getId());
            picsUserRoleDao.batchInsertPicsUserRole(request,userId);
        }

//        if (Constant.PICS_USER.equals(userInfo.getUserType())) {
//            Integer seqNo = dao.getNextSeqValue();
//            userInfo.setSeqNo(seqNo);
//            request.setUserInfo(userInfo);
//
//            logger.info("create internalPicsUser");
//            dao.createPicsUser(userInfo);
//
//            if (!CollectionUtils.isEmpty(request.getRoleIdList())) {
//                logger.info("add internalPicsUser role");
//                picsUserRoleDao.batchInsertPicsUserRole(request,userId);
//            }
//        }
//
//        if (Constant.NO_PICS_USER.equals(userInfo.getUserType())) {
//            Integer seqNo = internalNoPicsUserDao.getNextSeqValue();
//            userInfo.setSeqNo(seqNo);
//            request.setUserInfo(userInfo);
//
//            logger.info("create internalNoPicsUser");
//            internalNoPicsUserDao.createNoPicsUser(userInfo);
//
//            if (!CollectionUtils.isEmpty(request.getRoleIdList())) {
//                logger.info("add internalPicsUser role");
//                noPicsUserRoleDao.batchInsertNoPicsUserRoles(request,userId);
//            }
//        }

        return "Create successfully";
    }

    public InternalNoPicsUserDetailResponse loadUserProfile(SrchAllUserResult request) {
        if (request == null || request.getId() == null) {
            logger.info("Invalid request: missing user info");
            return null;
        }
        // getUserInfo by userType
//        InternalUserInfo userInfo;
//        List<String> userRoles;
//        if (Constant.PICS_USER.equals(request.getUserType())) {
//            userInfo = dao.findPicsUserById(request.getId());
//            if (ObjectUtils.isEmpty(userInfo)) {
//                return internalUserDetails;
//            }
//            userRoles = picsUserRoleDao.findPicsUserRoles(userInfo);
//        } else if (Constant.NO_PICS_USER.equals(request.getUserType())) {
//            userInfo = internalNoPicsUserDao.findNoPicsUserById(request.getId());
//            if (ObjectUtils.isEmpty(userInfo)) {
//                return internalUserDetails;
//            }
//            userRoles = noPicsUserRoleDao.findNoPicsUserRoles(Integer.
//                    valueOf(userInfo.getSeqNo()));
//        } else {
//            return internalUserDetails;
//        }
        // setUserInfo
       val userInfo = dao.findPicsUserDetailById(request.getId());

       val  userRoles = picsUserRoleDao.findPicsUserRoles(userInfo.getId());

        // setUserRoles
        if (!CollectionUtils.isEmpty(userRoles)) {
            List<Long> roleResultList = roleDao.selectRolesByRoleIds(userRoles);
            userInfo.setRoleResultList(roleResultList);
        }
        return userInfo;
    }

    public Boolean updateUserProfile(InternalUserDetails request, String userId,String loginType) {
        if (request == null || request.getInternalUserInfo() == null || StringUtils.isEmpty(userId)) {
            logger.info("Invalid request");
            return false;
        }

        InternalPicsUser userInfo = request.getInternalUserInfo();
        userInfo.setUpdateBy(userId);
        userInfo.setUpdateByType(loginType);
        userInfo.setCreateByType(loginType);
        userInfo.setDeleteByType(loginType);

        List<Long> roleList = request.getRoleResultList();

        InternalPicsUser oldPicsUserInfo = dao.findPicsUserById(userInfo.getId());
        oldPicsUserInfo.setUpdateByType(loginType);
        oldPicsUserInfo.setCreateByType(loginType);
        oldPicsUserInfo.setDeleteByType(loginType);

        List<Long> oldUserRoles = picsUserRoleDao.findPicsUserRoles(oldPicsUserInfo.getId());

        List<Long> addRoles = new ArrayList<>(roleList);
        addRoles.removeAll(oldUserRoles);

        List<Long> delRoles = new ArrayList<>(oldUserRoles);
        delRoles.removeAll(roleList);

        List<Long> updRoles = new ArrayList<>(roleList);
        updRoles.retainAll(oldUserRoles);

        // 执行对应的数据库操作
        if (!addRoles.isEmpty()) {
            picsUserRoleDao.addPicsUserRoles(addRoles, userInfo, userId);
        }
        if (!updRoles.isEmpty()) {
            List<PicsUserRole> picsUserRoles = picsUserRoleDao.getPicsUserRolesByAkPost(updRoles, oldPicsUserInfo);
            picsUserRoleDao.updatePicsUserRoles(picsUserRoles, userInfo, userId);
        }
        if (!delRoles.isEmpty()) {
            picsUserRoleDao.delPicsUserRoles(delRoles, oldPicsUserInfo, userId);
        }


        dao.updPicsUserById(userInfo);

//        if (Constant.PICS_USER.equals(userInfo.getUserType())) {
//            InternalUserInfo oldPicsUserInfo = dao.findPicsUserById(userInfo.getId());
//            List<String> oldUserRoles = picsUserRoleDao.findPicsUserRoles(oldPicsUserInfo);
//
//            List<String> addRoles = new ArrayList<>(roleList);
//            addRoles.removeAll(oldUserRoles);
//
//            List<String> delRoles = new ArrayList<>(oldUserRoles);
//            delRoles.removeAll(roleList);
//
//            List<String> updRoles = new ArrayList<>(roleList);
//            updRoles.retainAll(oldUserRoles);
//
//              // 执行对应的数据库操作
//            if (!addRoles.isEmpty()) {
//                picsUserRoleDao.addPicsUserRoles(addRoles, userInfo, userId);
//            }
//            if (!updRoles.isEmpty()) {
//                List<PicsUserRole> picsUserRoles = picsUserRoleDao.getPicsUserRolesByAkPost(updRoles, oldPicsUserInfo);
//                picsUserRoleDao.updatePicsUserRoles(picsUserRoles, userInfo, userId);
//            }
//            if (!delRoles.isEmpty()) {
//                picsUserRoleDao.delPicsUserRoles(delRoles, oldPicsUserInfo, userId);
//            }
//
//
//            dao.updPicsUserById(userInfo);
//        }
//
//        if (Constant.NO_PICS_USER.equals(userInfo.getUserType())) {
//            List<String> oldUserRoles = noPicsUserRoleDao.findNoPicsUserRoles(Integer.valueOf(userInfo.getSeqNo()));
//
//                List<String> addRoles = new ArrayList<>(roleList);
//                addRoles.removeAll(oldUserRoles); // 新增角色 = 新列表 - 旧列表
//
//                List<String> delRoles = new ArrayList<>(oldUserRoles);
//                delRoles.removeAll(roleList); // 删除角色 = 旧列表 - 新列表
//
//                // 执行批量操作
//                if (!addRoles.isEmpty()) {
//                    noPicsUserRoleDao.addNoPicsUserRoles(addRoles, Integer.valueOf(userInfo.getSeqNo()), userId);
//                }
//                if (!delRoles.isEmpty()) {
//                    noPicsUserRoleDao.delNoPicsUserRoles(delRoles, Integer.valueOf(userInfo.getSeqNo()), userId);
//                }
//
//            internalNoPicsUserDao.updNoPicsUserById(userInfo);
//        }
        return true;
    }

    public Boolean deletedUserProfile(SrchAllUserResult request, String userId) {
        if (request == null || request.getId() == null) {
            logger.info("Invalid request: missing user info");
            return false;
        }

        InternalPicsUser picsUser = dao.findPicsUserById(request.getId());
        if (picsUser == null) {
            logger.warn("PICS user not found for ID: {}", request.getId());
            return false;
        }

        picsUserRoleDao.moveAllRolesOfPicsUser(picsUser, userId);
        dao.delPicsUserById(request.getId(), userId);

//        switch (request.getUserType()) {
//            case Constant.PICS_USER:
//                InternalUserInfo picsUser = dao.findPicsUserById(request.getId());
//                if (picsUser == null) {
//                    logger.warn("PICS user not found for ID: {}", request.getId());
//                    return false;
//                }
//
//                picsUserRoleDao.moveAllRolesOfPicsUser(picsUser, userId);
//                dao.delPicsUserById(request.getId(), userId);
//                break;
//
//            case Constant.NO_PICS_USER:
//                InternalUserInfo noPicsUser = internalNoPicsUserDao.findNoPicsUserById(request.getId());
//                if (noPicsUser == null) {
//                    logger.warn("No-PICS user not found for ID: {}", request.getId());
//                    return false;
//                }
//
//                noPicsUserRoleDao.moveAllRolesOfNoPicsUser(noPicsUser, userId);
//                internalNoPicsUserDao.delNoPicsUser(request.getId(), userId);
//                break;
//
//            default:
//                logger.warn("Unsupported user type: {}", request.getUserType());
//                return false;
//        }
        return true;
    }

    public InternalPicsUser updCaseRefByUserId(UpdCaseRefReq request, String accId,String loginType)throws SystemException{
        if (ObjectUtils.isEmpty(request)){
            throw  new SystemException("Invalid request");
        }

        InternalPicsUser sourcePicsUser = dao.fetchPicsUserByAkPost(accId);

        if (ObjectUtils.isEmpty(sourcePicsUser)){
            throw  new SystemException("User is not found in database");
        }

        InternalPicsUser targetPicsUser = new InternalPicsUser();
        BeanUtils.copyProperties(sourcePicsUser,targetPicsUser);
        BeanUtils.copyProperties(request,targetPicsUser);

        targetPicsUser.setUpdateByType(loginType);
        dao.updCaseRefByUserId(targetPicsUser);

        return dao.fetchPicsUserByAkPost(accId);
    }

    public InternalPicsUser loadCaseRefByUserId(String accId){
        return dao.fetchPicsUserByAkPost(accId);
    }

    public Map<String, PrivilegeItem> findUserPrivilegesByAkPost(Long akPost){
        Map<String, PrivilegeItem> privilegesMap = new HashMap<>();

        List<InternalUserPrivilege> userPrivilegeList = internalUserDao.getUserPrivilegeByAkPost(akPost);

        for (InternalUserPrivilege privilege: userPrivilegeList) {
            PrivilegeItem privilegeItem = new PrivilegeItem();
            privilegeItem.setCanCreate(privilege.isCanCreate());
            privilegeItem.setCanDelete(privilege.isCanCreate());
            privilegeItem.setCanView(privilege.isCanView());
            privilegeItem.setCanEdit(privilege.isCanEdit());

            privilegesMap.put(privilege.getFunctionCode(), privilegeItem);
        }
        return privilegesMap;
    }

    public InternalPicsUser findActiveUserByAkPost(Long akPost){
        return dao.findActiveUserByAPost(akPost);
    }

    public void updateCaseRefByAkPost(String akPost, String caseRef,String loginType){
        dao.updateCaseRefByAkPost(akPost, caseRef,loginType);
    }
    public InternalPicsUser getInternalPicsUserByUi(String ui){
        return dao.getInternalPicsUserByUi(ui);
    }
}