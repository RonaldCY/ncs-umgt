package org.hkp.streams2.base.service;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dto.role_function.create.CreateRoleFunctionRequest;
import org.hkp.streams2.base.dto.role_function.create.CreateRoleFunctionResponse;
import org.hkp.streams2.base.dto.role_function.create.mapper.CreateRoleFunctionMapper;
import org.hkp.streams2.base.dto.role_function.search.SearchRoleFunctionRequest;
import org.hkp.streams2.base.dto.role_function.search.SearchRoleFunctionResponse;
import org.hkp.streams2.base.dto.role_function.search.mapper.SearchRoleFunctionMapper;
import org.hkp.streams2.base.dto.role_function.update.UpdateRoleFunctionRequest;
import org.hkp.streams2.base.dto.role_function.update.UpdateRoleFunctionResponse;
import org.hkp.streams2.base.dto.role_function.update.mapper.UpdateRoleFunctionMapper;
import org.hkp.streams2.base.dto.role_function.delete.DeleteRoleFunctionRequest;
import org.hkp.streams2.base.dto.role_function.delete.DeleteRoleFunctionResponse;
import org.hkp.streams2.base.dto.role_function.delete.mapper.DeleteRoleFunctionMapper;
import org.hkp.streams2.base.model.RoleFunction;
import org.hkp.streams2.base.dao.role_function.RoleFunctionDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.hkp.streams2.base.exception.SystemException;

import java.util.List;
import java.util.stream.Collectors;
import java.lang.Exception;

@Service
@Transactional(rollbackFor = Exception.class)
public class RoleFunctionService {

    private final Logger logger = LogManager.getLogger(RoleFunctionService.class);

    @Autowired
    private RoleFunctionDao dao;

    public SearchRoleFunctionResponse searchQuery(SearchRoleFunctionRequest request){
        logger.info("search roleFunction");

        val result = dao.findByCriteria(request.toMap());
        val count = dao.countByCriteria(request.toMap());

        val dtoList = result.stream().map(SearchRoleFunctionMapper.INSTANCE::modelToResponse).collect(Collectors.toList());

        logger.info("Done search roleFunction");
        return new SearchRoleFunctionResponse(dtoList, count);
    }

    public CreateRoleFunctionResponse createRoleFunction(CreateRoleFunctionRequest request, String userId){
        logger.info("create roleFunction");

        RoleFunction roleFunction = CreateRoleFunctionMapper.INSTANCE.dtoToModel(request);
        dao.insert(roleFunction, userId);

        RoleFunction updated = dao.findById(roleFunction.getId());

        logger.info("Done create roleFunction");
        return CreateRoleFunctionMapper.INSTANCE.modelToResponse(updated);
    }

    public UpdateRoleFunctionResponse updateRoleFunction(UpdateRoleFunctionRequest request, String userId) throws SystemException{
        logger.info("update roleFunction");

        RoleFunction roleFunction = UpdateRoleFunctionMapper.INSTANCE.dtoToModel(request);
        dao.update(roleFunction, userId);

        RoleFunction updated = dao.findById(request.getId());
        logger.info("Done update roleFunction");

        return UpdateRoleFunctionMapper.INSTANCE.modelToResponse(updated);
    }

    public DeleteRoleFunctionResponse deleteRoleFunction(DeleteRoleFunctionRequest request, String userId) {
        logger.info("delete roleFunction");

        RoleFunction roleFunction = DeleteRoleFunctionMapper.INSTANCE.dtoToModel(request);
        dao.delete(roleFunction, userId);

        logger.info("Done delete roleFunction");
        return DeleteRoleFunctionMapper.INSTANCE.modelToResponse(roleFunction);
    }

}