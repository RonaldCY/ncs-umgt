package org.hkp.streams2.base.service;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.audit.AuditLoginType;
import org.hkp.streams2.base.audit.AuditTrailApi;
import org.hkp.streams2.base.dto.maintenance_alert.create.CreateMaintenanceAlertRequest;
import org.hkp.streams2.base.dto.maintenance_alert.create.CreateMaintenanceAlertResponse;
import org.hkp.streams2.base.dto.maintenance_alert.create.mapper.CreateMaintenanceAlertMapper;
import org.hkp.streams2.base.dto.maintenance_alert.search.SearchMaintenanceAlertRequest;
import org.hkp.streams2.base.dto.maintenance_alert.search.SearchMaintenanceAlertResponse;
import org.hkp.streams2.base.dto.maintenance_alert.search.mapper.SearchMaintenanceAlertMapper;
import org.hkp.streams2.base.dto.maintenance_alert.update.UpdateMaintenanceAlertRequest;
import org.hkp.streams2.base.dto.maintenance_alert.update.UpdateMaintenanceAlertResponse;
import org.hkp.streams2.base.dto.maintenance_alert.update.mapper.UpdateMaintenanceAlertMapper;
import org.hkp.streams2.base.dto.maintenance_alert.delete.DeleteMaintenanceAlertRequest;
import org.hkp.streams2.base.dto.maintenance_alert.delete.DeleteMaintenanceAlertResponse;
import org.hkp.streams2.base.dto.maintenance_alert.delete.mapper.DeleteMaintenanceAlertMapper;
import org.hkp.streams2.base.model.MaintenanceAlert;
import org.hkp.streams2.base.dao.maintenance_alert.MaintenanceAlertDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.hkp.streams2.base.exception.SystemException;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.lang.Exception;

@Service
@Transactional(rollbackFor = Exception.class)
public class MaintenanceAlertService {

    private final Logger logger = LogManager.getLogger(MaintenanceAlertService.class);

    @Autowired
    private MaintenanceAlertDao dao;

    @Autowired
    private AuditTrailApi auditTrailApi;
    public List<Map<String,String>> searchMaintenanceAlert(String accId,String loginType){
        logger.info("search maintenanceAlert List");

        val result = dao.getMaintenanceAlertList(loginType);

        auditTrailApi.simpleLog(AuditTrailApi.AuditContext.simpleLogBuilder(
                AuditLoginType.fromValue(loginType),
                accId,
                "",
                "Load Maintenance Alert",
                "QUERY",
                "Load Maintenance Alert"
        ).build(), accId);
        logger.info("Done search maintenanceAlert List");
        return result;
    }
    public SearchMaintenanceAlertResponse searchQuery(SearchMaintenanceAlertRequest request){
        logger.info("search maintenanceAlert");

        val result = dao.findByCriteria(request.toMap());
        val count = dao.countByCriteria(request.toMap());

        val dtoList = result.stream().map(SearchMaintenanceAlertMapper.INSTANCE::modelToResponse).collect(Collectors.toList());

        logger.info("Done search maintenanceAlert");
        return new SearchMaintenanceAlertResponse(dtoList, count);
    }

    public CreateMaintenanceAlertResponse createMaintenanceAlert(CreateMaintenanceAlertRequest request, String userId){
        logger.info("create maintenanceAlert");

        MaintenanceAlert maintenanceAlert = CreateMaintenanceAlertMapper.INSTANCE.dtoToModel(request);
        dao.insert(maintenanceAlert, userId);

        MaintenanceAlert updated = dao.findById(maintenanceAlert.getId());

        logger.info("Done create maintenanceAlert");
        return CreateMaintenanceAlertMapper.INSTANCE.modelToResponse(updated);
    }

    public UpdateMaintenanceAlertResponse updateMaintenanceAlert(UpdateMaintenanceAlertRequest request, String userId) throws SystemException{
        logger.info("update maintenanceAlert");

        MaintenanceAlert maintenanceAlert = UpdateMaintenanceAlertMapper.INSTANCE.dtoToModel(request);
        dao.update(maintenanceAlert, userId);

        MaintenanceAlert updated = dao.findById(request.getMaintId());
        logger.info("Done update maintenanceAlert");

        return UpdateMaintenanceAlertMapper.INSTANCE.modelToResponse(updated);
    }

    public DeleteMaintenanceAlertResponse deleteMaintenanceAlert(DeleteMaintenanceAlertRequest request, String userId) {
        logger.info("delete maintenanceAlert");

        MaintenanceAlert maintenanceAlert = DeleteMaintenanceAlertMapper.INSTANCE.dtoToModel(request);
        dao.delete(maintenanceAlert, userId);

        logger.info("Done delete maintenanceAlert");
        return DeleteMaintenanceAlertMapper.INSTANCE.modelToResponse(maintenanceAlert);
    }

}