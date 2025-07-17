package org.hkp.streams2.base.service;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dao.user_group_privilege_assignment.UserGroupPrivilegeAssignmentDao;
import org.hkp.streams2.base.dto.user_group_privilege_assignment.create.CreateUserGroupPrivilegeAssignmentRequest;
import org.hkp.streams2.base.dto.user_group_privilege_assignment.create.CreateUserGroupPrivilegeAssignmentResponse;
import org.hkp.streams2.base.dto.user_group_privilege_assignment.create.mapper.CreateUserGroupPrivilegeAssignmentMapper;
import org.hkp.streams2.base.dto.user_group_privilege_assignment.delete.DeleteUserGroupPrivilegeAssignmentRequest;
import org.hkp.streams2.base.dto.user_group_privilege_assignment.delete.DeleteUserGroupPrivilegeAssignmentResponse;
import org.hkp.streams2.base.dto.user_group_privilege_assignment.delete.mapper.DeleteUserGroupPrivilegeAssignmentMapper;
import org.hkp.streams2.base.dto.user_group_privilege_assignment.search.SearchUserGroupPrivilegeAssignmentRequest;
import org.hkp.streams2.base.dto.user_group_privilege_assignment.search.SearchUserGroupPrivilegeAssignmentResponse;
import org.hkp.streams2.base.dto.user_group_privilege_assignment.search.mapper.SearchUserGroupPrivilegeAssignmentMapper;
import org.hkp.streams2.base.dto.user_group_privilege_assignment.update.UpdateUserGroupPrivilegeAssignmentRequest;
import org.hkp.streams2.base.dto.user_group_privilege_assignment.update.UpdateUserGroupPrivilegeAssignmentResponse;
import org.hkp.streams2.base.dto.user_group_privilege_assignment.update.mapper.UpdateUserGroupPrivilegeAssignmentMapper;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.model.UserGroupPrivilegeAssignment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
@Transactional(rollbackFor = Exception.class)
public class UserGroupPrivilegeAssignmentService {

    private final Logger logger = LogManager.getLogger(UserGroupPrivilegeAssignmentService.class);

    @Autowired
    private UserGroupPrivilegeAssignmentDao dao;

    public SearchUserGroupPrivilegeAssignmentResponse searchQuery(SearchUserGroupPrivilegeAssignmentRequest request){
        logger.info("search userGroupPrivilegeAssignment");

        val result = dao.findByCriteria(request.toMap());
        val count = dao.countByCriteria(request.toMap());

        val dtoList = result.stream().map(SearchUserGroupPrivilegeAssignmentMapper.INSTANCE::modelToResponse).collect(Collectors.toList());

        logger.info("Done search userGroupPrivilegeAssignment");
        return new SearchUserGroupPrivilegeAssignmentResponse(dtoList, count);
    }

    public CreateUserGroupPrivilegeAssignmentResponse createUserGroupPrivilegeAssignment(CreateUserGroupPrivilegeAssignmentRequest request, String userId){
        logger.info("create userGroupPrivilegeAssignment");

        UserGroupPrivilegeAssignment userGroupPrivilegeAssignment = CreateUserGroupPrivilegeAssignmentMapper.INSTANCE.dtoToModel(request);
        dao.insert(userGroupPrivilegeAssignment, userId);

        UserGroupPrivilegeAssignment updated = dao.findById(userGroupPrivilegeAssignment.getId());

        logger.info("Done create userGroupPrivilegeAssignment");
        return CreateUserGroupPrivilegeAssignmentMapper.INSTANCE.modelToResponse(updated);
    }

    public UpdateUserGroupPrivilegeAssignmentResponse updateUserGroupPrivilegeAssignment(UpdateUserGroupPrivilegeAssignmentRequest request, String userId) throws SystemException{
        logger.info("update userGroupPrivilegeAssignment");

        UserGroupPrivilegeAssignment userGroupPrivilegeAssignment = UpdateUserGroupPrivilegeAssignmentMapper.INSTANCE.dtoToModel(request);
        dao.update(userGroupPrivilegeAssignment, userId);

        UserGroupPrivilegeAssignment updated = dao.findById(request.getId());
        logger.info("Done update userGroupPrivilegeAssignment");

        return UpdateUserGroupPrivilegeAssignmentMapper.INSTANCE.modelToResponse(updated);
    }

    public DeleteUserGroupPrivilegeAssignmentResponse deleteUserGroupPrivilegeAssignment(DeleteUserGroupPrivilegeAssignmentRequest request, String userId) {
        logger.info("delete userGroupPrivilegeAssignment");

        UserGroupPrivilegeAssignment userGroupPrivilegeAssignment = DeleteUserGroupPrivilegeAssignmentMapper.INSTANCE.dtoToModel(request);
        dao.delete(userGroupPrivilegeAssignment, userId);

        logger.info("Done delete userGroupPrivilegeAssignment");
        return DeleteUserGroupPrivilegeAssignmentMapper.INSTANCE.modelToResponse(userGroupPrivilegeAssignment);
    }

}