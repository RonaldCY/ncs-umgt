package org.hkp.streams2.base.controller;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.response.ResponseWrapper;
import org.hkp.streams2.base.dto.maintenance_alert_user_group.create.CreateMaintenanceAlertUserGroupRequest;
import org.hkp.streams2.base.dto.maintenance_alert_user_group.search.SearchMaintenanceAlertUserGroupRequest;
import org.hkp.streams2.base.dto.maintenance_alert_user_group.update.UpdateMaintenanceAlertUserGroupRequest;
import org.hkp.streams2.base.dto.maintenance_alert_user_group.delete.DeleteMaintenanceAlertUserGroupRequest;
import org.hkp.streams2.base.response.SystemResponseHelper;
import org.hkp.streams2.base.service.MaintenanceAlertUserGroupService;
import org.hkp.streams2.base.exception.SystemException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("internal-usr-mgmt-svc")
public class MaintenanceAlertUserGroupController {

    private final Logger logger = LogManager.getLogger(MaintenanceAlertUserGroupController.class);

    @Autowired
    private MaintenanceAlertUserGroupService maintenanceAlertUserGroupService;


    @PostMapping("/api/v1/maintenance-alert-user-group")
    public ResponseEntity<ResponseWrapper> searchMaintenanceAlertUserGroup(@RequestBody SearchMaintenanceAlertUserGroupRequest request){
        val result  = maintenanceAlertUserGroupService.searchQuery(request);
        return SystemResponseHelper.ok("Search MaintenanceAlertUserGroup successfully", result);
    }

    @PostMapping("/api/v1/maintenance-alert-user-group/create")
    public ResponseEntity<ResponseWrapper> createMaintenanceAlertUserGroup(@RequestBody CreateMaintenanceAlertUserGroupRequest request,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="accName") String accName){
        val result = maintenanceAlertUserGroupService.createMaintenanceAlertUserGroup(request, accId);
        return SystemResponseHelper.ok("Create MaintenanceAlertUserGroup successfully", result);
    }

    @PostMapping("/api/v1/maintenance-alert-user-group/{id}/update")
    public ResponseEntity<ResponseWrapper> updateMaintenanceAlertUserGroup(@RequestBody UpdateMaintenanceAlertUserGroupRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="accName") String accName) throws SystemException {
        request.setId(id);
        val result = maintenanceAlertUserGroupService.updateMaintenanceAlertUserGroup(request, accId);
        return SystemResponseHelper.ok("Update MaintenanceAlertUserGroup successfully", result);
    }

    @PostMapping("/api/v1/maintenance-alert-user-group/{id}/delete")
    public ResponseEntity<ResponseWrapper> deleteMaintenanceAlertUserGroup(@RequestBody DeleteMaintenanceAlertUserGroupRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="accName") String accName) throws SystemException {
        request.setId(id);
        val result = maintenanceAlertUserGroupService.deleteMaintenanceAlertUserGroup(request, accId);
        return SystemResponseHelper.ok("Delete MaintenanceAlertUserGroup successfully", result);
    }
}