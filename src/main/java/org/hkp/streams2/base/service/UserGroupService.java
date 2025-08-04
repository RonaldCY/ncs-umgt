package org.hkp.streams2.base.service;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dao.user_group.UserGroupDao;
import org.hkp.streams2.base.dto.user_group.create.CreateUserGroupRequest;
import org.hkp.streams2.base.dto.user_group.create.CreateUserGroupResponse;
import org.hkp.streams2.base.dto.user_group.create.mapper.CreateUserGroupMapper;
import org.hkp.streams2.base.dto.user_group.delete.DeleteUserGroupRequest;
import org.hkp.streams2.base.dto.user_group.delete.DeleteUserGroupResponse;
import org.hkp.streams2.base.dto.user_group.delete.mapper.DeleteUserGroupMapper;
import org.hkp.streams2.base.dto.user_group.search.SearchUserGroupRequest;
import org.hkp.streams2.base.dto.user_group.search.SearchUserGroupResponse;
import org.hkp.streams2.base.dto.user_group.search.mapper.SearchUserGroupMapper;
import org.hkp.streams2.base.dto.user_group.update.UpdateUserGroupRequest;
import org.hkp.streams2.base.dto.user_group.update.UpdateUserGroupResponse;
import org.hkp.streams2.base.dto.user_group.update.mapper.UpdateUserGroupMapper;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.model.UserGroup;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional(rollbackFor = Exception.class)
public class UserGroupService {

    private final Logger logger = LogManager.getLogger(UserGroupService.class);

    @Autowired
    private UserGroupDao dao;

    public List<UserGroup> getUserGroups(String type, boolean ind) {
       return dao.getUserGroups(Map.of(
               "type",type,
               "ind",ind
       ));
    }
    public SearchUserGroupResponse searchQuery(SearchUserGroupRequest request){
        logger.info("search userGroup");

        val result = dao.findByCriteria(request.toMap());
        val count = dao.countByCriteria(request.toMap());

        val dtoList = result.stream().map(SearchUserGroupMapper.INSTANCE::modelToResponse).collect(Collectors.toList());

        logger.info("Done search userGroup");
        return new SearchUserGroupResponse(dtoList, count);
    }

    public CreateUserGroupResponse createUserGroup(CreateUserGroupRequest request, String userId){
        logger.info("create userGroup");

        UserGroup userGroup = CreateUserGroupMapper.INSTANCE.dtoToModel(request);
        dao.insert(userGroup, userId);

        UserGroup updated = dao.findById(userGroup.getId());

        logger.info("Done create userGroup");
        return CreateUserGroupMapper.INSTANCE.modelToResponse(updated);
    }

    public UpdateUserGroupResponse updateUserGroup(UpdateUserGroupRequest request, String userId) throws SystemException{
        logger.info("update userGroup");

        UserGroup userGroup = UpdateUserGroupMapper.INSTANCE.dtoToModel(request);
        dao.update(userGroup, userId);

        UserGroup updated = dao.findById(request.getId());
        logger.info("Done update userGroup");

        return UpdateUserGroupMapper.INSTANCE.modelToResponse(updated);
    }

    public DeleteUserGroupResponse deleteUserGroup(DeleteUserGroupRequest request, String userId) {
        logger.info("delete userGroup");

        UserGroup userGroup = DeleteUserGroupMapper.INSTANCE.dtoToModel(request);
        dao.delete(userGroup, userId);

        logger.info("Done delete userGroup");
        return DeleteUserGroupMapper.INSTANCE.modelToResponse(userGroup);
    }

}