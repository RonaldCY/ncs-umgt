package org.hkp.streams2.base.service;

import lombok.val;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.audit.AuditActionType;
import org.hkp.streams2.base.audit.AuditLoginType;
import org.hkp.streams2.base.audit.AuditTrailApi;
import org.hkp.streams2.base.criteria.CriteriaMap;
import org.hkp.streams2.base.dao.internal_no_pics_user.InternalNoPicsUserDao;
import org.hkp.streams2.base.dao.internal_pics_user.InternalPicsUserDao;
import org.hkp.streams2.base.dao.no_pics_user_role.NoPicsUserRoleDao;
import org.hkp.streams2.base.dao.role.RoleDao;
import org.hkp.streams2.base.dto.SearchResponse;
import org.hkp.streams2.base.dto.internal_no_pics_user.create.CreateInternalNoPicsUserReq;
import org.hkp.streams2.base.dto.internal_no_pics_user.create.CreateInternalNoPicsUserRequest;
import org.hkp.streams2.base.dto.internal_no_pics_user.create.CreateInternalNoPicsUserResponse;
import org.hkp.streams2.base.dto.internal_no_pics_user.create.mapper.CreateInternalNoPicsUserMapper;
import org.hkp.streams2.base.dto.internal_no_pics_user.delete.DeleteInternalNoPicsUserRequest;
import org.hkp.streams2.base.dto.internal_no_pics_user.delete.DeleteInternalNoPicsUserResponse;
import org.hkp.streams2.base.dto.internal_no_pics_user.delete.mapper.DeleteInternalNoPicsUserMapper;
import org.hkp.streams2.base.dto.internal_no_pics_user.search.*;
import org.hkp.streams2.base.dto.internal_no_pics_user.search.mapper.SearchInternalNoPicsUserMapper;
import org.hkp.streams2.base.dto.internal_no_pics_user.update.UpdateInternalNoPicsUserRequest;
import org.hkp.streams2.base.dto.internal_no_pics_user.update.UpdateInternalNoPicsUserResponse;
import org.hkp.streams2.base.dto.internal_no_pics_user.update.mapper.UpdateInternalNoPicsUserMapper;
import org.hkp.streams2.base.dto.internal_pics_user.search.SrchAllUserResult;
import org.hkp.streams2.base.dto.internal_pics_user.update.UpdCaseRefReq;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.model.InternalNoPicsUser;
import org.hkp.streams2.base.model.NoPicsUserRole;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional(rollbackFor = Exception.class)
public class InternalNoPicsUserService {

    private final Logger logger = LogManager.getLogger(InternalNoPicsUserService.class);

    @Autowired
    private InternalNoPicsUserDao dao;

    @Autowired
    private InternalPicsUserDao picsUserDao;

    @Autowired
    private NoPicsUserRoleDao noPicsUserRoleDao;

    @Autowired
    private RoleDao roleDao;

    @Autowired
    private AuditTrailApi auditTrailApi;
    public SearchResponse<SearchNoPicsUserResponse> searchInternalNoPics(SearchNoPicsUserRequest request, String accId, String loginType) {
        logger.info("search internal No Pics User");

        val result = dao.searchInternalNoPics(request);
        val count = dao.countInternalNoPics(request);

        auditTrailApi.simpleLog(AuditTrailApi.AuditContext.simpleLogBuilder(
                AuditLoginType.fromValue(loginType),
                accId,
                "",
                "Search Internal No Pics User",
                AuditActionType.SEARCH.getValue(),
                "Search Criteria Request \n" + request.toMap()
        ).build());

        logger.info("Done search internal No Pics User");
        return new SearchResponse<SearchNoPicsUserResponse>(result, count);
    }

    public SearchInternalNoPicsUserResponse searchQuery(SearchInternalNoPicsUserRequest request){
        logger.info("search internalNoPicsUser");

        val result = dao.findByCriteria(request.toMap());
        val count = dao.countByCriteria(request.toMap());

        val dtoList = result.stream().map(SearchInternalNoPicsUserMapper.INSTANCE::modelToResponse).collect(Collectors.toList());

        logger.info("Done search internalNoPicsUser");
        return new SearchInternalNoPicsUserResponse(dtoList, count);
    }

    public CreateInternalNoPicsUserResponse createInternalNoPicsUser(CreateInternalNoPicsUserRequest request, String userId){
        logger.info("create internalNoPicsUser");

        InternalNoPicsUser internalNoPicsUser = CreateInternalNoPicsUserMapper.INSTANCE.dtoToModel(request);
        dao.insert(internalNoPicsUser, userId);

        InternalNoPicsUser updated = dao.findById(internalNoPicsUser.getId());

        logger.info("Done create internalNoPicsUser");
        return CreateInternalNoPicsUserMapper.INSTANCE.modelToResponse(updated);
    }

    public UpdateInternalNoPicsUserResponse updateInternalNoPicsUser(UpdateInternalNoPicsUserRequest request, String userId) throws SystemException{
        logger.info("update internalNoPicsUser");

        InternalNoPicsUser internalNoPicsUser = UpdateInternalNoPicsUserMapper.INSTANCE.dtoToModel(request);
        dao.update(internalNoPicsUser, userId);

        InternalNoPicsUser updated = dao.findById(request.getId());
        logger.info("Done update internalNoPicsUser");

        return UpdateInternalNoPicsUserMapper.INSTANCE.modelToResponse(updated);
    }

    public DeleteInternalNoPicsUserResponse deleteInternalNoPicsUser(DeleteInternalNoPicsUserRequest request, String userId) {
        logger.info("delete internalNoPicsUser");

        InternalNoPicsUser internalNoPicsUser = DeleteInternalNoPicsUserMapper.INSTANCE.dtoToModel(request);
        dao.delete(internalNoPicsUser, userId);

        //todo update deleteByType sql

        logger.info("Done delete internalNoPicsUser");
        return DeleteInternalNoPicsUserMapper.INSTANCE.modelToResponse(internalNoPicsUser);
    }

    public InternalNoPicsUser createInternalNoPics(CreateInternalNoPicsUserReq request, String userId, String loginType) throws SystemException {
        if (request == null || request.getUserInfo() == null || StringUtils.isEmpty(userId)) {
            throw new SystemException("Invalid request: missing user info", null);
        }

        Boolean exists = dao.checkIsUiExists(request.getUserInfo().getOfficerUi());
        if (exists){
            throw new SystemException("The current UI already exists and cannot be added", null);
        }

        int countByEmailExists = dao.countByEmail(request.getUserInfo().getEmail());
        if (countByEmailExists > 0){
            throw new SystemException("The current Email already exists and cannot be added", null);
        }

        val internalNoPicsUser = dao.insert(request.getUserInfo(), userId);

        if (!CollectionUtils.isEmpty(request.getRoleIdList())) {
            logger.info("add internalPicsUser role");
            request.getUserInfo().setId(internalNoPicsUser.getId());
            noPicsUserRoleDao.batchInsertNoPicsUserRoles(request,userId);
        }

        String functionName = "Create Internal No PICS User";
        String action = "CREATE";
        String description = "Create Internal No PICS User";
        auditTrailApi.dataLog(
                AuditTrailApi.AuditContext.dataLogBuilder(
                        AuditLoginType.fromValue(loginType),
                        userId,
                        null,
                        functionName,
                        action,
                        description,
                        null,
                        request).build()
        );

        return internalNoPicsUser;
    }

    public InternalNoPicsUserDetails loadInternalNoPicsUser(SrchAllUserResult request, String accId, String loginType) {
        InternalNoPicsUserDetails internalNoPicsUserDetails = new InternalNoPicsUserDetails();
        if (request == null || request.getId() == null) {
            return internalNoPicsUserDetails;
        }

        val userInfo = dao.findById(request.getId());
        internalNoPicsUserDetails.setInternalNoPicsUserInfo(userInfo);

        val  userRoles = noPicsUserRoleDao.findNoPicsUserRoles(request.getId());

        // setUserRoles
        if (!CollectionUtils.isEmpty(userRoles)) {
            List<Long> roleResultList = roleDao.selectRolesByRoleIds(userRoles);
            internalNoPicsUserDetails.setRoleResultList(roleResultList);
        }

        auditTrailApi.simpleLog(AuditTrailApi.AuditContext.simpleLogBuilder(
                AuditLoginType.fromValue(loginType),
                accId,
                "",
                "View Internal No PICS User",
                "VIEW",
                "View Internal No PICS User"
        ).build(),request.getId().toString());

        return internalNoPicsUserDetails;
    }

    public Boolean updateInternalNoPics(InternalNoPicsUserDetails request, String userId, String loginType) throws SystemException {
        if (request == null || request.getInternalNoPicsUserInfo() == null || StringUtils.isEmpty(userId)) {
            logger.info("Invalid request");
            throw new SystemException("Invalid request", null);
        }

        int countByEmailExists = dao.countByEmailAndIdNot(request.getInternalNoPicsUserInfo().getEmail(),request.getInternalNoPicsUserInfo().getId());
        if (countByEmailExists > 0){
            throw new SystemException("The current Email already exists and cannot be added", null);
        }

        InternalNoPicsUser userInfo = request.getInternalNoPicsUserInfo();
        userInfo.setUpdateBy(userId);

        List<Long> roleList = request.getRoleResultList();

        InternalNoPicsUser oldNoPicsUserInfo = dao.findNoPicsUserById(userInfo.getId());
        List<Long> oldUserRoles = noPicsUserRoleDao.findNoPicsUserRoles(userInfo.getId());

        List<Long> addRoles = new ArrayList<>(roleList);
        addRoles.removeAll(oldUserRoles);

        List<Long> delRoles = new ArrayList<>(oldUserRoles);
        delRoles.removeAll(roleList);

        List<Long> updRoles = new ArrayList<>(roleList);
        updRoles.retainAll(oldUserRoles);

        // 执行对应的数据库操作
        if (!addRoles.isEmpty()) {
            noPicsUserRoleDao.addNoPicsUserRoles(addRoles, userInfo.getId(), userId,request.getInternalNoPicsUserInfo().getUpdateByType());
        }
        if (!updRoles.isEmpty()) {
            List<NoPicsUserRole> noPicsUserRoles = noPicsUserRoleDao.getNoPicsUserRolesByAkPost(updRoles, oldNoPicsUserInfo);
            noPicsUserRoleDao.updateNoPicsUserRoles(noPicsUserRoles, userInfo, userId,request.getInternalNoPicsUserInfo().getUpdateByType());
        }
        if (!delRoles.isEmpty()) {
            noPicsUserRoleDao.delNoPicsUserRoles(delRoles, oldNoPicsUserInfo.getId(), userId,request.getInternalNoPicsUserInfo().getUpdateByType());
        }

        dao.updNoPicsUserById(userInfo);

        String functionName = "Update Internal No Pics User";
        String action = "UPDATE";
        String description = "Update Internal No Pics User";
        auditTrailApi.dataLog(
                AuditTrailApi.AuditContext.dataLogBuilder(
                        AuditLoginType.fromValue(loginType),
                        userId,
                        null,
                        functionName,
                        action,
                        description,
                        oldNoPicsUserInfo,
                        dao.findNoPicsUserById(userInfo.getId())).build()
        );

        return true;
    }

    public Boolean deletedInternalNoPics(SrchAllUserResult request, String userId,String loginType) {
        if (request == null || request.getId() == null) {
            logger.info("Invalid request: missing user info");
            return false;
        }

        val picsUser = dao.findNoPicsUserById(request.getId());
        if (picsUser == null) {
            return false;
        }

        noPicsUserRoleDao.moveAllRolesOfNoPicsUser(picsUser, userId,loginType);
        dao.delNoPicsUser(request.getId(), userId,loginType);

        auditTrailApi.simpleLog(AuditTrailApi.AuditContext.simpleLogBuilder(
                AuditLoginType.fromValue(loginType),
                userId,
                "",
                "Delete Internal No Pics",
                "DELETE",
                "Delete Internal No Pics"
        ).build(), String.valueOf(request.getId()));

        return true;
    }
    public InternalNoPicsUser getInternalNoPicsUserByUi(String ui){
        return dao.getInternalNoPicsUserByUi(ui);
    }
    public InternalNoPicsUser findByUi(String ui){
        return dao.findByUi(ui);
    }

    public InternalNoPicsUser loadCaseRefByUserId(String accId,String loginType){
        auditTrailApi.simpleLog(AuditTrailApi.AuditContext.simpleLogBuilder(
                AuditLoginType.fromValue(loginType),
                accId,
                "",
                "View Case Reference",
                "VIEW",
                "View Case Reference"
        ).build(), accId);

        return dao.findById(Long.valueOf(accId));
    }

    public InternalNoPicsUser updCaseRefByUserId(UpdCaseRefReq request, String accId,String loginType)throws SystemException{
        if (ObjectUtils.isEmpty(request)){
            throw  new SystemException("Invalid request");
        }

        InternalNoPicsUser sourcePicsUser = dao.findById(Long.valueOf(accId));

        if (ObjectUtils.isEmpty(sourcePicsUser)){
            throw  new SystemException("User is not found in database");
        }

        dao.updateCaseReferenceByNonPicsUserId(Long.valueOf(accId), request.getCaseReference(),loginType);

        String functionName = "Change Reference";
        String action = "UPDATE";
        String description = "User Change Reference";
        auditTrailApi.dataLog(
                AuditTrailApi.AuditContext.dataLogBuilder(
                        AuditLoginType.fromValue(loginType),
                        accId,
                        null,
                        functionName,
                        action,
                        description,
                        sourcePicsUser,
                        request).build()
        );

        return dao.findById(Long.valueOf(accId));
    }
}