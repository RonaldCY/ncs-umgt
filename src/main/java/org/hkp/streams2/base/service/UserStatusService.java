package org.hkp.streams2.base.service;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dao.user_status.UserStatusDao;
import org.hkp.streams2.base.dto.user_status.create.CreateUserStatusRequest;
import org.hkp.streams2.base.dto.user_status.create.CreateUserStatusResponse;
import org.hkp.streams2.base.dto.user_status.create.mapper.CreateUserStatusMapper;
import org.hkp.streams2.base.dto.user_status.delete.DeleteUserStatusRequest;
import org.hkp.streams2.base.dto.user_status.delete.DeleteUserStatusResponse;
import org.hkp.streams2.base.dto.user_status.delete.mapper.DeleteUserStatusMapper;
import org.hkp.streams2.base.dto.user_status.search.SearchUserStatusRequest;
import org.hkp.streams2.base.dto.user_status.search.SearchUserStatusResponse;
import org.hkp.streams2.base.dto.user_status.search.mapper.SearchUserStatusMapper;
import org.hkp.streams2.base.dto.user_status.update.UpdateUserStatusRequest;
import org.hkp.streams2.base.dto.user_status.update.UpdateUserStatusResponse;
import org.hkp.streams2.base.dto.user_status.update.mapper.UpdateUserStatusMapper;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.model.UserStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
@Transactional(rollbackFor = Exception.class)
public class UserStatusService {

    private final Logger logger = LogManager.getLogger(UserStatusService.class);

    @Autowired
    private UserStatusDao dao;

    public SearchUserStatusResponse searchQuery(SearchUserStatusRequest request){
        logger.info("search userStatus");

        val result = dao.findByCriteria(request.toMap());
        val count = dao.countByCriteria(request.toMap());

        val dtoList = result.stream().map(SearchUserStatusMapper.INSTANCE::modelToResponse).collect(Collectors.toList());

        logger.info("Done search userStatus");
        return new SearchUserStatusResponse(dtoList, count);
    }

    public CreateUserStatusResponse createUserStatus(CreateUserStatusRequest request, String userId){
        logger.info("create userStatus");

        UserStatus userStatus = CreateUserStatusMapper.INSTANCE.dtoToModel(request);
        dao.insert(userStatus, userId);

        UserStatus updated = dao.findById(userStatus.getId());

        logger.info("Done create userStatus");
        return CreateUserStatusMapper.INSTANCE.modelToResponse(updated);
    }

    public UpdateUserStatusResponse updateUserStatus(UpdateUserStatusRequest request, String userId) throws SystemException{
        logger.info("update userStatus");

        UserStatus userStatus = UpdateUserStatusMapper.INSTANCE.dtoToModel(request);
        dao.update(userStatus, userId);

        UserStatus updated = dao.findById(request.getId());
        logger.info("Done update userStatus");

        return UpdateUserStatusMapper.INSTANCE.modelToResponse(updated);
    }

    public DeleteUserStatusResponse deleteUserStatus(DeleteUserStatusRequest request, String userId) {
        logger.info("delete userStatus");

        UserStatus userStatus = DeleteUserStatusMapper.INSTANCE.dtoToModel(request);
        dao.delete(userStatus, userId);

        logger.info("Done delete userStatus");
        return DeleteUserStatusMapper.INSTANCE.modelToResponse(userStatus);
    }

}