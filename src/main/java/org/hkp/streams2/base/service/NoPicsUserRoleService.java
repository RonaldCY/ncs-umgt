package org.hkp.streams2.base.service;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dao.no_pics_user_role.NoPicsUserRoleDao;
import org.hkp.streams2.base.dto.no_pics_user_role.create.CreateNoPicsUserRoleRequest;
import org.hkp.streams2.base.dto.no_pics_user_role.create.CreateNoPicsUserRoleResponse;
import org.hkp.streams2.base.dto.no_pics_user_role.create.mapper.CreateNoPicsUserRoleMapper;
import org.hkp.streams2.base.dto.no_pics_user_role.delete.DeleteNoPicsUserRoleRequest;
import org.hkp.streams2.base.dto.no_pics_user_role.delete.DeleteNoPicsUserRoleResponse;
import org.hkp.streams2.base.dto.no_pics_user_role.delete.mapper.DeleteNoPicsUserRoleMapper;
import org.hkp.streams2.base.dto.no_pics_user_role.search.SearchNoPicsUserRoleRequest;
import org.hkp.streams2.base.dto.no_pics_user_role.search.SearchNoPicsUserRoleResponse;
import org.hkp.streams2.base.dto.no_pics_user_role.search.mapper.SearchNoPicsUserRoleMapper;
import org.hkp.streams2.base.dto.no_pics_user_role.update.UpdateNoPicsUserRoleRequest;
import org.hkp.streams2.base.dto.no_pics_user_role.update.UpdateNoPicsUserRoleResponse;
import org.hkp.streams2.base.dto.no_pics_user_role.update.mapper.UpdateNoPicsUserRoleMapper;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.model.NoPicsUserRole;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
@Transactional(rollbackFor = Exception.class)
public class NoPicsUserRoleService {

    private final Logger logger = LogManager.getLogger(NoPicsUserRoleService.class);

    @Autowired
    private NoPicsUserRoleDao dao;

    public SearchNoPicsUserRoleResponse searchQuery(SearchNoPicsUserRoleRequest request){
        logger.info("search noPicsUserRole");

        val result = dao.findByCriteria(request.toMap());
        val count = dao.countByCriteria(request.toMap());

        val dtoList = result.stream().map(SearchNoPicsUserRoleMapper.INSTANCE::modelToResponse).collect(Collectors.toList());

        logger.info("Done search noPicsUserRole");
        return new SearchNoPicsUserRoleResponse(dtoList, count);
    }

    public CreateNoPicsUserRoleResponse createNoPicsUserRole(CreateNoPicsUserRoleRequest request, String userId){
        logger.info("create noPicsUserRole");

        NoPicsUserRole noPicsUserRole = CreateNoPicsUserRoleMapper.INSTANCE.dtoToModel(request);
        dao.insert(noPicsUserRole, userId);

        NoPicsUserRole updated = dao.findById(noPicsUserRole.getId());

        logger.info("Done create noPicsUserRole");
        return CreateNoPicsUserRoleMapper.INSTANCE.modelToResponse(updated);
    }

    public UpdateNoPicsUserRoleResponse updateNoPicsUserRole(UpdateNoPicsUserRoleRequest request, String userId) throws SystemException{
        logger.info("update noPicsUserRole");

        NoPicsUserRole noPicsUserRole = UpdateNoPicsUserRoleMapper.INSTANCE.dtoToModel(request);
        dao.update(noPicsUserRole, userId);

        NoPicsUserRole updated = dao.findById(request.getId());
        logger.info("Done update noPicsUserRole");

        return UpdateNoPicsUserRoleMapper.INSTANCE.modelToResponse(updated);
    }

    public DeleteNoPicsUserRoleResponse deleteNoPicsUserRole(DeleteNoPicsUserRoleRequest request, String userId) {
        logger.info("delete noPicsUserRole");

        NoPicsUserRole noPicsUserRole = DeleteNoPicsUserRoleMapper.INSTANCE.dtoToModel(request);
        dao.delete(noPicsUserRole, userId);

        logger.info("Done delete noPicsUserRole");
        return DeleteNoPicsUserRoleMapper.INSTANCE.modelToResponse(noPicsUserRole);
    }

}