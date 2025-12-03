package org.hkp.streams2.base.service;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dto.maintenance_alert_user_group.create.CreateMaintenanceAlertUserGroupRequest;
import org.hkp.streams2.base.dto.maintenance_alert_user_group.create.CreateMaintenanceAlertUserGroupResponse;
import org.hkp.streams2.base.dto.maintenance_alert_user_group.create.mapper.CreateMaintenanceAlertUserGroupMapper;
import org.hkp.streams2.base.dto.maintenance_alert_user_group.search.SearchMaintenanceAlertUserGroupRequest;
import org.hkp.streams2.base.dto.maintenance_alert_user_group.search.SearchMaintenanceAlertUserGroupResponse;
import org.hkp.streams2.base.dto.maintenance_alert_user_group.search.mapper.SearchMaintenanceAlertUserGroupMapper;
import org.hkp.streams2.base.dto.maintenance_alert_user_group.update.UpdateMaintenanceAlertUserGroupRequest;
import org.hkp.streams2.base.dto.maintenance_alert_user_group.update.UpdateMaintenanceAlertUserGroupResponse;
import org.hkp.streams2.base.dto.maintenance_alert_user_group.update.mapper.UpdateMaintenanceAlertUserGroupMapper;
import org.hkp.streams2.base.dto.maintenance_alert_user_group.delete.DeleteMaintenanceAlertUserGroupRequest;
import org.hkp.streams2.base.dto.maintenance_alert_user_group.delete.DeleteMaintenanceAlertUserGroupResponse;
import org.hkp.streams2.base.dto.maintenance_alert_user_group.delete.mapper.DeleteMaintenanceAlertUserGroupMapper;
import org.hkp.streams2.base.model.MaintenanceAlertUserGroup;
import org.hkp.streams2.base.dao.maintenance_alert_user_group.MaintenanceAlertUserGroupDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.hkp.streams2.base.exception.SystemException;

import java.util.List;
import java.util.stream.Collectors;
import java.lang.Exception;

@Service
@Transactional(rollbackFor = Exception.class)
public class MaintenanceAlertUserGroupService {

    private final Logger logger = LogManager.getLogger(MaintenanceAlertUserGroupService.class);

    @Autowired
    private MaintenanceAlertUserGroupDao dao;

    public SearchMaintenanceAlertUserGroupResponse searchQuery(SearchMaintenanceAlertUserGroupRequest request){
        logger.info("search maintenanceAlertUserGroup");

        val result = dao.findByCriteria(request.toMap());
        val count = dao.countByCriteria(request.toMap());

        val dtoList = result.stream().map(SearchMaintenanceAlertUserGroupMapper.INSTANCE::modelToResponse).collect(Collectors.toList());

        logger.info("Done search maintenanceAlertUserGroup");
        return new SearchMaintenanceAlertUserGroupResponse(dtoList, count);
    }

    public CreateMaintenanceAlertUserGroupResponse createMaintenanceAlertUserGroup(CreateMaintenanceAlertUserGroupRequest request, String userId){
        logger.info("create maintenanceAlertUserGroup");

        MaintenanceAlertUserGroup maintenanceAlertUserGroup = CreateMaintenanceAlertUserGroupMapper.INSTANCE.dtoToModel(request);
        dao.insert(maintenanceAlertUserGroup, userId);

        MaintenanceAlertUserGroup updated = dao.findById(maintenanceAlertUserGroup.getId());

        logger.info("Done create maintenanceAlertUserGroup");
        return CreateMaintenanceAlertUserGroupMapper.INSTANCE.modelToResponse(updated);
    }

    public UpdateMaintenanceAlertUserGroupResponse updateMaintenanceAlertUserGroup(UpdateMaintenanceAlertUserGroupRequest request, String userId) throws SystemException{
        logger.info("update maintenanceAlertUserGroup");

        MaintenanceAlertUserGroup maintenanceAlertUserGroup = UpdateMaintenanceAlertUserGroupMapper.INSTANCE.dtoToModel(request);
        dao.update(maintenanceAlertUserGroup, userId);

        MaintenanceAlertUserGroup updated = dao.findById(request.getId());
        logger.info("Done update maintenanceAlertUserGroup");

        return UpdateMaintenanceAlertUserGroupMapper.INSTANCE.modelToResponse(updated);
    }

    public DeleteMaintenanceAlertUserGroupResponse deleteMaintenanceAlertUserGroup(DeleteMaintenanceAlertUserGroupRequest request, String userId) {
        logger.info("delete maintenanceAlertUserGroup");

        MaintenanceAlertUserGroup maintenanceAlertUserGroup = DeleteMaintenanceAlertUserGroupMapper.INSTANCE.dtoToModel(request);
        dao.delete(maintenanceAlertUserGroup, userId);

        logger.info("Done delete maintenanceAlertUserGroup");
        return DeleteMaintenanceAlertUserGroupMapper.INSTANCE.modelToResponse(maintenanceAlertUserGroup);
    }

}