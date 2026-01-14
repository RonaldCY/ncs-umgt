package org.hkp.streams2.base.service;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.audit.AuditActionType;
import org.hkp.streams2.base.audit.AuditLoginType;
import org.hkp.streams2.base.audit.AuditTrailApi;
import org.hkp.streams2.base.dto.SearchListResult;
import org.hkp.streams2.base.dto.role.search.SearchRole;
import org.hkp.streams2.base.dto.staff_user_role.create.CreateStaffUserRoleRequest;
import org.hkp.streams2.base.dto.staff_user_role.create.CreateStaffUserRoleResponse;
import org.hkp.streams2.base.dto.staff_user_role.create.mapper.CreateStaffUserRoleMapper;
import org.hkp.streams2.base.dto.staff_user_role.search.SearchStaffUserRoleRequest;
import org.hkp.streams2.base.dto.staff_user_role.search.SearchStaffUserRoleResponse;
import org.hkp.streams2.base.dto.staff_user_role.search.mapper.SearchStaffUserRoleMapper;
import org.hkp.streams2.base.dto.staff_user_role.update.UpdateStaffUserRoleRequest;
import org.hkp.streams2.base.dto.staff_user_role.update.UpdateStaffUserRoleResponse;
import org.hkp.streams2.base.dto.staff_user_role.update.mapper.UpdateStaffUserRoleMapper;
import org.hkp.streams2.base.dto.staff_user_role.delete.DeleteStaffUserRoleRequest;
import org.hkp.streams2.base.dto.staff_user_role.delete.DeleteStaffUserRoleResponse;
import org.hkp.streams2.base.dto.staff_user_role.delete.mapper.DeleteStaffUserRoleMapper;
import org.hkp.streams2.base.model.Role;
import org.hkp.streams2.base.model.StaffUserRole;
import org.hkp.streams2.base.dao.staff_user_role.StaffUserRoleDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.hkp.streams2.base.exception.SystemException;

import java.util.List;
import java.util.stream.Collectors;
import java.lang.Exception;

@Service
@Transactional(rollbackFor = Exception.class)
public class StaffUserRoleService {

    private final Logger logger = LogManager.getLogger(StaffUserRoleService.class);

    @Autowired
    private StaffUserRoleDao dao;

    @Autowired
    private AuditTrailApi auditTrailApi;
    public SearchListResult<Role> searchStaffSelectRoleList(SearchRole request, String accId, String loginType){
        logger.info("search staff user select role list");

        val result = dao.searchStaffRoleList(request);
        val count = dao.countSearchStaffRoleList(request);

        auditTrailApi.simpleLog(AuditTrailApi.AuditContext.simpleLogBuilder(
                AuditLoginType.fromValue(loginType),
                accId,
                "",
                "Search Staff Role List",
                AuditActionType.SEARCH.getValue(),
                "Search Criteria Request \n" + request.toMap()
        ).build());

        logger.info("Done search staff user select role list");
        return new SearchListResult<>(result, count);
    }
    public SearchStaffUserRoleResponse searchQuery(SearchStaffUserRoleRequest request){
        logger.info("search staffUserRole");

        val result = dao.findByCriteria(request.toMap());
        val count = dao.countByCriteria(request.toMap());

        val dtoList = result.stream().map(SearchStaffUserRoleMapper.INSTANCE::modelToResponse).collect(Collectors.toList());

        logger.info("Done search staffUserRole");
        return new SearchStaffUserRoleResponse(dtoList, count);
    }

    public CreateStaffUserRoleResponse createStaffUserRole(CreateStaffUserRoleRequest request, String userId){
        logger.info("create staffUserRole");

        StaffUserRole staffUserRole = CreateStaffUserRoleMapper.INSTANCE.dtoToModel(request);
        dao.insert(staffUserRole, userId);

        StaffUserRole updated = dao.findById(staffUserRole.getId());

        logger.info("Done create staffUserRole");
        return CreateStaffUserRoleMapper.INSTANCE.modelToResponse(updated);
    }

    public UpdateStaffUserRoleResponse updateStaffUserRole(UpdateStaffUserRoleRequest request, String userId) throws SystemException{
        logger.info("update staffUserRole");

        StaffUserRole staffUserRole = UpdateStaffUserRoleMapper.INSTANCE.dtoToModel(request);
        dao.update(staffUserRole, userId);

        StaffUserRole updated = dao.findById(request.getId());
        logger.info("Done update staffUserRole");

        return UpdateStaffUserRoleMapper.INSTANCE.modelToResponse(updated);
    }

    public DeleteStaffUserRoleResponse deleteStaffUserRole(DeleteStaffUserRoleRequest request, String userId) {
        logger.info("delete staffUserRole");

        StaffUserRole staffUserRole = DeleteStaffUserRoleMapper.INSTANCE.dtoToModel(request);
        dao.delete(staffUserRole, userId);

        logger.info("Done delete staffUserRole");
        return DeleteStaffUserRoleMapper.INSTANCE.modelToResponse(staffUserRole);
    }

}