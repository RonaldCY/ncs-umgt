package org.hkp.streams2.base.service;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dto.role.create.CreateRoleRequest;
import org.hkp.streams2.base.dto.role.create.CreateRoleResponse;
import org.hkp.streams2.base.dto.role.create.mapper.CreateRoleMapper;
import org.hkp.streams2.base.dto.role.search.SearchRoleRequest;
import org.hkp.streams2.base.dto.role.search.SearchRoleResponse;
import org.hkp.streams2.base.dto.role.search.mapper.SearchRoleMapper;
import org.hkp.streams2.base.dto.role.update.UpdateRoleRequest;
import org.hkp.streams2.base.dto.role.update.UpdateRoleResponse;
import org.hkp.streams2.base.dto.role.update.mapper.UpdateRoleMapper;
import org.hkp.streams2.base.dto.role.delete.DeleteRoleRequest;
import org.hkp.streams2.base.dto.role.delete.DeleteRoleResponse;
import org.hkp.streams2.base.dto.role.delete.mapper.DeleteRoleMapper;
import org.hkp.streams2.base.model.Role;
import org.hkp.streams2.base.dao.role.RoleDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.hkp.streams2.base.exception.SystemException;

import java.util.List;
import java.util.stream.Collectors;
import java.lang.Exception;

@Service
@Transactional(rollbackFor = Exception.class)
public class RoleService {

    private final Logger logger = LogManager.getLogger(RoleService.class);

    @Autowired
    private RoleDao dao;

    public SearchRoleResponse searchQuery(SearchRoleRequest request){
        logger.info("search role");

        val result = dao.findByCriteria(request.toMap());
        val count = dao.countByCriteria(request.toMap());

        val dtoList = result.stream().map(SearchRoleMapper.INSTANCE::modelToResponse).collect(Collectors.toList());

        logger.info("Done search role");
        return new SearchRoleResponse(dtoList, count);
    }

    public CreateRoleResponse createRole(CreateRoleRequest request, String userId){
        logger.info("create role");

        Role role = CreateRoleMapper.INSTANCE.dtoToModel(request);
        dao.insert(role, userId);

        Role updated = dao.findById(role.getId());

        logger.info("Done create role");
        return CreateRoleMapper.INSTANCE.modelToResponse(updated);
    }

    public UpdateRoleResponse updateRole(UpdateRoleRequest request, String userId) throws SystemException{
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

}