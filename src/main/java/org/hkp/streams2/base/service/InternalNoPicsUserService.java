package org.hkp.streams2.base.service;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dao.internal_no_pics_user.InternalNoPicsUserDao;
import org.hkp.streams2.base.dao.no_pics_user_role.NoPicsUserRoleDao;
import org.hkp.streams2.base.dto.internal_no_pics_user.create.CreateInternalNoPicsUserRequest;
import org.hkp.streams2.base.dto.internal_no_pics_user.create.CreateInternalNoPicsUserResponse;
import org.hkp.streams2.base.dto.internal_no_pics_user.create.mapper.CreateInternalNoPicsUserMapper;
import org.hkp.streams2.base.dto.internal_no_pics_user.delete.DeleteInternalNoPicsUserRequest;
import org.hkp.streams2.base.dto.internal_no_pics_user.delete.DeleteInternalNoPicsUserResponse;
import org.hkp.streams2.base.dto.internal_no_pics_user.delete.mapper.DeleteInternalNoPicsUserMapper;
import org.hkp.streams2.base.dto.internal_no_pics_user.search.SearchInternalNoPicsUserRequest;
import org.hkp.streams2.base.dto.internal_no_pics_user.search.SearchInternalNoPicsUserResponse;
import org.hkp.streams2.base.dto.internal_no_pics_user.search.mapper.SearchInternalNoPicsUserMapper;
import org.hkp.streams2.base.dto.internal_no_pics_user.update.UpdateInternalNoPicsUserRequest;
import org.hkp.streams2.base.dto.internal_no_pics_user.update.UpdateInternalNoPicsUserResponse;
import org.hkp.streams2.base.dto.internal_no_pics_user.update.mapper.UpdateInternalNoPicsUserMapper;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.model.InternalNoPicsUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
@Transactional(rollbackFor = Exception.class)
public class InternalNoPicsUserService {

    private final Logger logger = LogManager.getLogger(InternalNoPicsUserService.class);

    @Autowired
    private InternalNoPicsUserDao dao;

    @Autowired
    private NoPicsUserRoleDao noPicsUserRoleDao;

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

        logger.info("Done delete internalNoPicsUser");
        return DeleteInternalNoPicsUserMapper.INSTANCE.modelToResponse(internalNoPicsUser);
    }
}