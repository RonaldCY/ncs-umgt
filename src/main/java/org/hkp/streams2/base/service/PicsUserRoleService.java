package org.hkp.streams2.base.service;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dao.pics_user_role.PicsUserRoleDao;
import org.hkp.streams2.base.dto.pics_user_role.create.CreatePicsUserRoleRequest;
import org.hkp.streams2.base.dto.pics_user_role.create.CreatePicsUserRoleResponse;
import org.hkp.streams2.base.dto.pics_user_role.create.mapper.CreatePicsUserRoleMapper;
import org.hkp.streams2.base.dto.pics_user_role.delete.DeletePicsUserRoleRequest;
import org.hkp.streams2.base.dto.pics_user_role.delete.DeletePicsUserRoleResponse;
import org.hkp.streams2.base.dto.pics_user_role.delete.mapper.DeletePicsUserRoleMapper;
import org.hkp.streams2.base.dto.pics_user_role.search.SearchPicsUserRoleRequest;
import org.hkp.streams2.base.dto.pics_user_role.search.SearchPicsUserRoleResponse;
import org.hkp.streams2.base.dto.pics_user_role.search.mapper.SearchPicsUserRoleMapper;
import org.hkp.streams2.base.dto.pics_user_role.update.UpdatePicsUserRoleRequest;
import org.hkp.streams2.base.dto.pics_user_role.update.UpdatePicsUserRoleResponse;
import org.hkp.streams2.base.dto.pics_user_role.update.mapper.UpdatePicsUserRoleMapper;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.model.PicsUserRole;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
@Transactional(rollbackFor = Exception.class)
public class PicsUserRoleService {

    private final Logger logger = LogManager.getLogger(PicsUserRoleService.class);

    @Autowired
    private PicsUserRoleDao dao;

    public SearchPicsUserRoleResponse searchQuery(SearchPicsUserRoleRequest request){
        logger.info("search picsUserRole");

        val result = dao.findByCriteria(request.toMap());
        val count = dao.countByCriteria(request.toMap());

        val dtoList = result.stream().map(SearchPicsUserRoleMapper.INSTANCE::modelToResponse).collect(Collectors.toList());

        logger.info("Done search picsUserRole");
        return new SearchPicsUserRoleResponse(dtoList, count);
    }

    public CreatePicsUserRoleResponse createPicsUserRole(CreatePicsUserRoleRequest request, String userId){
        logger.info("create picsUserRole");

        PicsUserRole picsUserRole = CreatePicsUserRoleMapper.INSTANCE.dtoToModel(request);
        dao.insert(picsUserRole, userId);

        PicsUserRole updated = dao.findById(picsUserRole.getId());

        logger.info("Done create picsUserRole");
        return CreatePicsUserRoleMapper.INSTANCE.modelToResponse(updated);
    }

    public UpdatePicsUserRoleResponse updatePicsUserRole(UpdatePicsUserRoleRequest request, String userId) throws SystemException{
        logger.info("update picsUserRole");

        PicsUserRole picsUserRole = UpdatePicsUserRoleMapper.INSTANCE.dtoToModel(request);
        dao.update(picsUserRole, userId);

        PicsUserRole updated = dao.findById(request.getId());
        logger.info("Done update picsUserRole");

        return UpdatePicsUserRoleMapper.INSTANCE.modelToResponse(updated);
    }

    public DeletePicsUserRoleResponse deletePicsUserRole(DeletePicsUserRoleRequest request, String userId) {
        logger.info("delete picsUserRole");

        PicsUserRole picsUserRole = DeletePicsUserRoleMapper.INSTANCE.dtoToModel(request);
        dao.delete(picsUserRole, userId);

        logger.info("Done delete picsUserRole");
        return DeletePicsUserRoleMapper.INSTANCE.modelToResponse(picsUserRole);
    }

}