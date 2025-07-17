package org.hkp.streams2.base.service;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dto.user_role.create.CreateUserRoleRequest;
import org.hkp.streams2.base.dto.user_role.create.CreateUserRoleResponse;
import org.hkp.streams2.base.dto.user_role.create.mapper.CreateUserRoleMapper;
import org.hkp.streams2.base.dto.user_role.search.SearchUserRoleRequest;
import org.hkp.streams2.base.dto.user_role.search.SearchUserRoleResponse;
import org.hkp.streams2.base.dto.user_role.search.mapper.SearchUserRoleMapper;
import org.hkp.streams2.base.dto.user_role.update.UpdateUserRoleRequest;
import org.hkp.streams2.base.dto.user_role.update.UpdateUserRoleResponse;
import org.hkp.streams2.base.dto.user_role.update.mapper.UpdateUserRoleMapper;
import org.hkp.streams2.base.dto.user_role.delete.DeleteUserRoleRequest;
import org.hkp.streams2.base.dto.user_role.delete.DeleteUserRoleResponse;
import org.hkp.streams2.base.dto.user_role.delete.mapper.DeleteUserRoleMapper;
import org.hkp.streams2.base.model.UserRole;
import org.hkp.streams2.base.dao.user_role.UserRoleDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.hkp.streams2.base.exception.SystemException;

import java.util.List;
import java.util.stream.Collectors;
import java.lang.Exception;

@Service
@Transactional(rollbackFor = Exception.class)
public class UserRoleService {

    private final Logger logger = LogManager.getLogger(UserRoleService.class);

    @Autowired
    private UserRoleDao dao;

    public SearchUserRoleResponse searchQuery(SearchUserRoleRequest request){
        logger.info("search userRole");

        val result = dao.findByCriteria(request.toMap());
        val count = dao.countByCriteria(request.toMap());

        val dtoList = result.stream().map(SearchUserRoleMapper.INSTANCE::modelToResponse).collect(Collectors.toList());

        logger.info("Done search userRole");
        return new SearchUserRoleResponse(dtoList, count);
    }

    public CreateUserRoleResponse createUserRole(CreateUserRoleRequest request, String userId){
        logger.info("create userRole");

        UserRole userRole = CreateUserRoleMapper.INSTANCE.dtoToModel(request);
        dao.insert(userRole, userId);

        UserRole updated = dao.findById(userRole.getId());

        logger.info("Done create userRole");
        return CreateUserRoleMapper.INSTANCE.modelToResponse(updated);
    }

    public UpdateUserRoleResponse updateUserRole(UpdateUserRoleRequest request, String userId) throws SystemException{
        logger.info("update userRole");

        UserRole userRole = UpdateUserRoleMapper.INSTANCE.dtoToModel(request);
        dao.update(userRole, userId);

        UserRole updated = dao.findById(request.getId());
        logger.info("Done update userRole");

        return UpdateUserRoleMapper.INSTANCE.modelToResponse(updated);
    }

    public DeleteUserRoleResponse deleteUserRole(DeleteUserRoleRequest request, String userId) {
        logger.info("delete userRole");

        UserRole userRole = DeleteUserRoleMapper.INSTANCE.dtoToModel(request);
        dao.delete(userRole, userId);

        logger.info("Done delete userRole");
        return DeleteUserRoleMapper.INSTANCE.modelToResponse(userRole);
    }

}