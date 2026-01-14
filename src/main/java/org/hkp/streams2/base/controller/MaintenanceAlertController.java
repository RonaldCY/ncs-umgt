package org.hkp.streams2.base.controller;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.response.ResponseWrapper;
import org.hkp.streams2.base.dto.maintenance_alert.create.CreateMaintenanceAlertRequest;
import org.hkp.streams2.base.dto.maintenance_alert.search.SearchMaintenanceAlertRequest;
import org.hkp.streams2.base.dto.maintenance_alert.update.UpdateMaintenanceAlertRequest;
import org.hkp.streams2.base.dto.maintenance_alert.delete.DeleteMaintenanceAlertRequest;
import org.hkp.streams2.base.response.SystemResponseHelper;
import org.hkp.streams2.base.service.MaintenanceAlertService;
import org.hkp.streams2.base.exception.SystemException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("internal-usr-mgmt-svc")
public class MaintenanceAlertController {

    private final Logger logger = LogManager.getLogger(MaintenanceAlertController.class);

    @Autowired
    private MaintenanceAlertService maintenanceAlertService;

    @GetMapping("/api/v1/maintenance-alert/get-alert-map")
    public ResponseEntity<ResponseWrapper> searchMaintenanceAlertList(@RequestHeader(value = "accUi") String accUi,
                                                                      @RequestHeader(value = "accId") String accId,
                                                                      @RequestHeader(value = "loginType") String loginType) {
        val result = maintenanceAlertService.searchMaintenanceAlert(accId,loginType);
        return SystemResponseHelper.ok("Search MaintenanceAlert List successfully", result);
    }

    @PostMapping("/api/v1/maintenance-alert")
    public ResponseEntity<ResponseWrapper> searchMaintenanceAlert(@RequestBody SearchMaintenanceAlertRequest request) {
        val result = maintenanceAlertService.searchQuery(request);
        return SystemResponseHelper.ok("Search MaintenanceAlert successfully", result);
    }

    @PostMapping("/api/v1/maintenance-alert/create")
    public ResponseEntity<ResponseWrapper> createMaintenanceAlert(@RequestBody CreateMaintenanceAlertRequest request,
                                                                  @RequestHeader(value = "accUi") String accUi,
                                                                  @RequestHeader(value = "accId") String accId,
                                                                  @RequestHeader(value = "accName") String accName) {
        val result = maintenanceAlertService.createMaintenanceAlert(request, accId);
        return SystemResponseHelper.ok("Create MaintenanceAlert successfully", result);
    }

    @PostMapping("/api/v1/maintenance-alert/{id}/update")
    public ResponseEntity<ResponseWrapper> updateMaintenanceAlert(@RequestBody UpdateMaintenanceAlertRequest request, @PathVariable("id") Long id,
                                                                  @RequestHeader(value = "accUi") String accUi,
                                                                  @RequestHeader(value = "accId") String accId,
                                                                  @RequestHeader(value = "accName") String accName) throws SystemException {
        request.setMaintId(id);
        val result = maintenanceAlertService.updateMaintenanceAlert(request, accId);
        return SystemResponseHelper.ok("Update MaintenanceAlert successfully", result);
    }

    @PostMapping("/api/v1/maintenance-alert/{id}/delete")
    public ResponseEntity<ResponseWrapper> deleteMaintenanceAlert(@RequestBody DeleteMaintenanceAlertRequest request, @PathVariable("id") Long id,
                                                                  @RequestHeader(value = "accUi") String accUi,
                                                                  @RequestHeader(value = "accId") String accId,
                                                                  @RequestHeader(value = "accName") String accName) throws SystemException {
        val result = maintenanceAlertService.deleteMaintenanceAlert(request, accId);
        return SystemResponseHelper.ok("Delete MaintenanceAlert successfully", result);
    }
}