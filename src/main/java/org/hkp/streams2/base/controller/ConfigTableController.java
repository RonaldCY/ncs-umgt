package org.hkp.streams2.base.controller;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dto.config_table.create.CreateConfigTableRequest;
import org.hkp.streams2.base.dto.config_table.delete.DeleteConfigTableRequest;
import org.hkp.streams2.base.dto.config_table.search.SearchConfigTableRequest;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.response.ResponseWrapper;
import org.hkp.streams2.base.response.SystemResponseHelper;
import org.hkp.streams2.base.service.ConfigTableService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("internal-usr-mgmt-svc")
public class ConfigTableController {

    private final Logger logger = LogManager.getLogger(ConfigTableController.class);

    @Autowired
    private ConfigTableService configTableService;


    @PostMapping("/api/v1/external-svc/config-table")
    public ResponseEntity<ResponseWrapper> searchConfigTable(@RequestBody SearchConfigTableRequest request){
        val result  = configTableService.searchQuery(request);
        return SystemResponseHelper.ok("Search ConfigTable successfully", result);
    }

    @PostMapping("/api/v1/external-svc/config-table/create")
    public ResponseEntity<ResponseWrapper> createConfigTable(@RequestBody CreateConfigTableRequest request,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType){
        val result = configTableService.createConfigTable(request, accId);
        return SystemResponseHelper.ok("Create ConfigTable successfully", result);
    }

//    @PostMapping("/api/v1/external-svc/config-table/{id}/update")
//    public ResponseEntity<ResponseWrapper> updateConfigTable(@RequestBody UpdateConfigTableRequest request, @PathVariable("id") Long id,
//                                                               @RequestHeader(value="accUi") String accUi,
//                                                               @RequestHeader(value="accId") String accId,
//                                                               @RequestHeader(value="loginType") String loginType) throws SystemException {
//        val result = configTableService.updateConfigTable(request, accId);
//        return SystemResponseHelper.ok("Update ConfigTable successfully", result);
//    }

    @PostMapping("/api/v1/external-svc/config-table/{id}/delete")
    public ResponseEntity<ResponseWrapper> deleteConfigTable(@RequestBody DeleteConfigTableRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType) throws SystemException {
        val result = configTableService.deleteConfigTable(request, accId);
        return SystemResponseHelper.ok("Delete ConfigTable successfully", result);
    }
}