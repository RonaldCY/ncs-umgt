package org.hkp.streams2.base.controller;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dto.master_data.create.CreateMasterDataRequest;
import org.hkp.streams2.base.dto.master_data.delete.DeleteMasterDataRequest;
import org.hkp.streams2.base.dto.master_data.search.SearchMasterDataRequest;
import org.hkp.streams2.base.dto.master_data.update.UpdateMasterDataRequest;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.response.ResponseWrapper;
import org.hkp.streams2.base.response.SystemResponseHelper;
import org.hkp.streams2.base.service.MasterDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class MasterDataController {

    private final Logger logger = LogManager.getLogger(MasterDataController.class);

    @Autowired
    private MasterDataService masterDataService;


    @PostMapping("/api/v1/external-svc/master-data")
    public ResponseEntity<ResponseWrapper> searchMasterData(@RequestBody SearchMasterDataRequest request){
        val result  = masterDataService.searchQuery(request);
        return SystemResponseHelper.ok("Search MasterData successfully", result);
    }

    @PostMapping("/api/v1/external-svc/master-data/create")
    public ResponseEntity<ResponseWrapper> createMasterData(@RequestBody CreateMasterDataRequest request,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="accName") String accName){
        val result = masterDataService.createMasterData(request, accId);
        return SystemResponseHelper.ok("Create MasterData successfully", result);
    }

    @PostMapping("/api/v1/external-svc/master-data/{id}/update")
    public ResponseEntity<ResponseWrapper> updateMasterData(@RequestBody UpdateMasterDataRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="accName") String accName) throws SystemException {
        request.setId(id);
        val result = masterDataService.updateMasterData(request, accId);
        return SystemResponseHelper.ok("Update MasterData successfully", result);
    }

    @PostMapping("/api/v1/external-svc/master-data/{id}/delete")
    public ResponseEntity<ResponseWrapper> deleteMasterData(@RequestBody DeleteMasterDataRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="accName") String accName) throws SystemException {
        request.setId(id);
        val result = masterDataService.deleteMasterData(request, accId);
        return SystemResponseHelper.ok("Delete MasterData successfully", result);
    }

    @GetMapping("/api/v1/master-data/map/corporates/{corpId}")
    public ResponseEntity<ResponseWrapper> getCorporateList(@PathVariable("corpId") String corpId,
                                            @RequestHeader(value="accUi") String accUi,
                                            @RequestHeader(value="accId") String accId,
                                            @RequestHeader(value="accName") String accName){
        val result = masterDataService.getCorporateListByCorpId(corpId);
        return SystemResponseHelper.ok("Search MasterData successfully", result);
    }


    @GetMapping("/api/v1/master-data/map/corporates/get-bank-map")
    public ResponseEntity<ResponseWrapper> getBankMap(@RequestHeader(value="accUi") String accUi,
                                                            @RequestHeader(value="accId") String accId,
                                                            @RequestHeader(value="accName") String accName){
        val result = masterDataService.getBankMap();
        return SystemResponseHelper.ok("Search Bank Map successfully", result);
    }
}