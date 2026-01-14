package org.hkp.streams2.base.service;

import lombok.val;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.audit.AuditActionType;
import org.hkp.streams2.base.audit.AuditLoginType;
import org.hkp.streams2.base.audit.AuditTrailApi;
import org.hkp.streams2.base.dao.role_function.RoleFunctionDao;
import org.hkp.streams2.base.dto.SearchListResult;
import org.hkp.streams2.base.dto.role.create.CreateRoleAndFunctionRequest;
import org.hkp.streams2.base.dto.role.create.CreateRoleRequest;
import org.hkp.streams2.base.dto.role.create.CreateRoleResponse;
import org.hkp.streams2.base.dto.role.create.mapper.CreateRoleMapper;
import org.hkp.streams2.base.dto.role.search.*;
import org.hkp.streams2.base.dto.role.search.mapper.SearchRoleMapper;
import org.hkp.streams2.base.dto.role.update.UpdateRoleAndFunctionRequest;
import org.hkp.streams2.base.dto.role.update.UpdateRoleRequest;
import org.hkp.streams2.base.dto.role.update.UpdateRoleResponse;
import org.hkp.streams2.base.dto.role.update.mapper.UpdateRoleMapper;
import org.hkp.streams2.base.dto.role.delete.DeleteRoleRequest;
import org.hkp.streams2.base.dto.role.delete.DeleteRoleResponse;
import org.hkp.streams2.base.dto.role.delete.mapper.DeleteRoleMapper;
import org.hkp.streams2.base.model.Role;
import org.hkp.streams2.base.dao.role.RoleDao;
import org.hkp.streams2.base.model.RoleFunction;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.hkp.streams2.base.exception.SystemException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.lang.Exception;

@Service
@Transactional(rollbackFor = Exception.class)
public class RoleService {

    private final Logger logger = LogManager.getLogger(RoleService.class);

    @Autowired
    private RoleDao dao;

    @Autowired
    private RoleFunctionDao roleFunctionDao;
    @Autowired
    private AuditTrailApi auditTrailApi;
    public SearchListResult<SearchRoleResult> searchRoleList(SearchRole request, String accId, String loginType) {
        logger.info("search role list");

        val result = dao.searchRole(request);
        val count = dao.countSearchRole(request);

        auditTrailApi.simpleLog(AuditTrailApi.AuditContext.simpleLogBuilder(
                AuditLoginType.fromValue(loginType),
                accId,
                "",
                "Search Role List",
                AuditActionType.SEARCH.getValue(),
                "Search Criteria Request \n" + request.toMap()
        ).build());

        logger.info("Done search role list");
        return new SearchListResult<>(result, count);
    }

    public SearchListResult<Role> searchSelectRoleList(SearchRole request, String accId, String loginType) {
        logger.info("search user select role list");

        val result = dao.searchSelectRoleList(request);
        val count = dao.countSearchSelectRoleList(request);

        auditTrailApi.simpleLog(AuditTrailApi.AuditContext.simpleLogBuilder(
                AuditLoginType.fromValue(loginType),
                accId,
                "",
                "Search Role List",
                AuditActionType.SEARCH.getValue(),
                "Search Criteria Request \n" + request.toMap()
        ).build());

        logger.info("Done search user select role list");
        return new SearchListResult<>(result, count);
    }

    public SearchRoleDetailResult getRoleDetail(Long id, String accId, String loginType) {
        logger.info("search role detail");

        val result = dao.getRoleDetailResult(id);

        auditTrailApi.simpleLog(AuditTrailApi.AuditContext.simpleLogBuilder(
                AuditLoginType.fromValue(loginType),
                accId,
                "",
                "View Role Detail By Id",
                "VIEW",
                "View Role Detail By Id"
        ).build(), id.toString());

        logger.info("Done search role detail");
        return result;
    }

    public SearchRoleResponse searchQuery(SearchRoleRequest request) {
        logger.info("search role");

        val result = dao.findByCriteria(request.toMap());
        val count = dao.countByCriteria(request.toMap());

        val dtoList = result.stream().map(SearchRoleMapper.INSTANCE::modelToResponse).collect(Collectors.toList());

        logger.info("Done search role");
        return new SearchRoleResponse(dtoList, count);
    }

    public CreateRoleResponse createRole(CreateRoleRequest request, String userId) {
        logger.info("create role");

        Role role = CreateRoleMapper.INSTANCE.dtoToModel(request);
        dao.insert(role, userId);

        Role updated = dao.findById(role.getId());

        logger.info("Done create role");
        return CreateRoleMapper.INSTANCE.modelToResponse(updated);
    }

    public UpdateRoleResponse updateRole(UpdateRoleRequest request, String userId) throws SystemException {
        logger.info("update role");

        Role role = UpdateRoleMapper.INSTANCE.dtoToModel(request);
        dao.update(role, userId);

        Role updated = dao.findById(request.getId());
        logger.info("Done update role");

        return UpdateRoleMapper.INSTANCE.modelToResponse(updated);
    }

    public DeleteRoleResponse deleteRole(DeleteRoleRequest request, String userId) {
        logger.info("delete role");

        Role role = DeleteRoleMapper.INSTANCE.dtoToModel(request);
        dao.delete(role, userId);

        logger.info("Done delete role");
        return DeleteRoleMapper.INSTANCE.modelToResponse(role);
    }


    public String validationRoleName(UpdateRoleAndFunctionRequest request) {
        int roleName = dao.getRoleName(request);
        if (roleName > 0) {
            return "The current input Role Name already exists";
        }
        return null;
    }

    public CreateRoleResponse createRoleFunction(CreateRoleAndFunctionRequest request, String userId, String loginType) {
        logger.info("create role function");

        Role role = CreateRoleMapper.INSTANCE.dtoToModel(request);
        dao.insert(role, userId);

        Role updated = dao.findById(role.getId());

        if (ObjectUtils.isNotEmpty(request) && ObjectUtils.isNotEmpty(request.getFunctionList())) {
            List<RoleFunction> createRoleFunction = request.getFunctionList().stream()
                    .map(func -> {
                        RoleFunction createFunction = new RoleFunction();
                        BeanUtils.copyProperties(func, createFunction);
                        createFunction.setRoleId(role.getId());
                        createFunction.setFunctionId(String.valueOf(func.getId()));
                        return createFunction;
                    })
                    .collect(Collectors.toList());
            roleFunctionDao.batchInsert(createRoleFunction, userId);
        }

        String functionName = "Create Role";
        String action = "CREATE";
        String description = "Create Role";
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

        logger.info("Done create role function");
        return CreateRoleMapper.INSTANCE.modelToResponse(updated);
    }

    public UpdateRoleResponse updateRoleFunction(UpdateRoleAndFunctionRequest request, String userId, String loginType) throws SystemException {
        logger.info("update role function");
        Role roleOld = dao.findById(request.getId());

        int updateRoleType = dao.getRoleType(request);
        if (updateRoleType > 0) {
            roleFunctionDao.deleteByRoleId(userId, request.getId());
        }

        Role role = UpdateRoleMapper.INSTANCE.dtoToModel(request);
        dao.update(role, userId);

        Role updated = dao.findById(role.getId());

        if (ObjectUtils.isNotEmpty(request) && ObjectUtils.isNotEmpty(request.getFunctionList())) {
            for (RoleFunction update : request.getFunctionList()) {
                Long id = Optional.ofNullable(update)
                        .map(RoleFunction::getId)
                        .orElse(null);

                if (ObjectUtils.isNotEmpty(request.getId()) && updateRoleType == 0 && id != null) {
                    roleFunctionDao.updateRoleFunction(update, userId);
                } else {
                    if (ObjectUtils.isNotEmpty(request.getId()) && updateRoleType == 0) {
                        update.setFunctionId(String.valueOf(update.getFunctionId()));
                    } else update.setFunctionId(String.valueOf(update.getId()));

                    roleFunctionDao.insert(update, userId);
                }
            }
        }

        String functionName = "Update Role";
        String action = "UPDATE";
        String description = "Update Role";
        auditTrailApi.dataLog(
                AuditTrailApi.AuditContext.dataLogBuilder(
                        AuditLoginType.fromValue(loginType),
                        userId,
                        null,
                        functionName,
                        action,
                        description,
                        roleOld,
                        request).build()
        );

        logger.info("Done update role function");
        return UpdateRoleMapper.INSTANCE.modelToResponse(updated);
    }

    public void deleteRoleFunction(Role request, String userId, String loginType) {
        logger.info("delete role function");

        dao.delete(request, userId);

        roleFunctionDao.deleteByRoleId(userId, request.getId());

        auditTrailApi.simpleLog(AuditTrailApi.AuditContext.simpleLogBuilder(
                AuditLoginType.fromValue(loginType),
                userId,
                "",
                "Delete Role",
                "DELETE",
                "Delete Role"
        ).build(), request.getId().toString());

        logger.info("Done delete role function");
    }
}
