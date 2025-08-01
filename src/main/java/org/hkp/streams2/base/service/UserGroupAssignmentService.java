package org.hkp.streams2.base.service;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dao.user_group_assignment.UserGroupAssignmentDao;
import org.hkp.streams2.base.dto.user_group_assignment.create.CreateUserGroupAssignmentRequest;
import org.hkp.streams2.base.dto.user_group_assignment.create.CreateUserGroupAssignmentResponse;
import org.hkp.streams2.base.dto.user_group_assignment.create.mapper.CreateUserGroupAssignmentMapper;
import org.hkp.streams2.base.dto.user_group_assignment.delete.DeleteUserGroupAssignmentRequest;
import org.hkp.streams2.base.dto.user_group_assignment.delete.DeleteUserGroupAssignmentResponse;
import org.hkp.streams2.base.dto.user_group_assignment.delete.mapper.DeleteUserGroupAssignmentMapper;
import org.hkp.streams2.base.dto.user_group_assignment.search.SearchUserGroupAssignmentRequest;
import org.hkp.streams2.base.dto.user_group_assignment.search.SearchUserGroupAssignmentResponse;
import org.hkp.streams2.base.dto.user_group_assignment.search.mapper.SearchUserGroupAssignmentMapper;
import org.hkp.streams2.base.dto.user_group_assignment.update.UpdateUserGroupAssignmentRequest;
import org.hkp.streams2.base.dto.user_group_assignment.update.UpdateUserGroupAssignmentResponse;
import org.hkp.streams2.base.dto.user_group_assignment.update.mapper.UpdateUserGroupAssignmentMapper;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.model.UserGroupAssignment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
@Transactional(rollbackFor = Exception.class)
public class UserGroupAssignmentService {

    private final Logger logger = LogManager.getLogger(UserGroupAssignmentService.class);

    @Autowired
    private UserGroupAssignmentDao dao;

    public SearchUserGroupAssignmentResponse searchQuery(SearchUserGroupAssignmentRequest request){
        logger.info("search userGroupAssignment");

        val result = dao.findByCriteria(request.toMap());
        val count = dao.countByCriteria(request.toMap());

        val dtoList = result.stream().map(SearchUserGroupAssignmentMapper.INSTANCE::modelToResponse).collect(Collectors.toList());

        logger.info("Done search userGroupAssignment");
        return new SearchUserGroupAssignmentResponse(dtoList, count);
    }

    public CreateUserGroupAssignmentResponse createUserGroupAssignment(CreateUserGroupAssignmentRequest request, String userId){
        logger.info("create userGroupAssignment");

        UserGroupAssignment userGroupAssignment = CreateUserGroupAssignmentMapper.INSTANCE.dtoToModel(request);
        dao.insert(userGroupAssignment, userId);

        UserGroupAssignment updated = dao.findById(userGroupAssignment.getId());

        logger.info("Done create userGroupAssignment");
        return CreateUserGroupAssignmentMapper.INSTANCE.modelToResponse(updated);
    }

    public UpdateUserGroupAssignmentResponse updateUserGroupAssignment(UpdateUserGroupAssignmentRequest request, String userId) throws SystemException{
        logger.info("update userGroupAssignment");

        UserGroupAssignment userGroupAssignment = UpdateUserGroupAssignmentMapper.INSTANCE.dtoToModel(request);
        dao.update(userGroupAssignment, userId);

        UserGroupAssignment updated = dao.findById(request.getId());
        logger.info("Done update userGroupAssignment");

        return UpdateUserGroupAssignmentMapper.INSTANCE.modelToResponse(updated);
    }

    public DeleteUserGroupAssignmentResponse deleteUserGroupAssignment(DeleteUserGroupAssignmentRequest request, String userId) {
        logger.info("delete userGroupAssignment");

        UserGroupAssignment userGroupAssignment = DeleteUserGroupAssignmentMapper.INSTANCE.dtoToModel(request);
        dao.delete(userGroupAssignment, userId);

        logger.info("Done delete userGroupAssignment");
        return DeleteUserGroupAssignmentMapper.INSTANCE.modelToResponse(userGroupAssignment);
    }

}