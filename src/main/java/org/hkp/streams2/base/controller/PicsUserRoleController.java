package org.hkp.streams2.base.controller;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dto.pics_user_role.create.CreatePicsUserRoleRequest;
import org.hkp.streams2.base.dto.pics_user_role.delete.DeletePicsUserRoleRequest;
import org.hkp.streams2.base.dto.pics_user_role.search.SearchPicsUserRoleRequest;
import org.hkp.streams2.base.dto.pics_user_role.update.UpdatePicsUserRoleRequest;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.response.ResponseWrapper;
import org.hkp.streams2.base.response.SystemResponseHelper;
import org.hkp.streams2.base.service.PicsUserRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class PicsUserRoleController {

    private final Logger logger = LogManager.getLogger(PicsUserRoleController.class);

    @Autowired
    private PicsUserRoleService picsUserRoleService;


    @PostMapping("/api/v1/internal-usr-mgmt-svc/pics-user-role")
    public ResponseEntity<ResponseWrapper> searchPicsUserRole(@RequestBody SearchPicsUserRoleRequest request){
        val result  = picsUserRoleService.searchQuery(request);
        return SystemResponseHelper.ok("Search PicsUserRole successfully", result);
    }

    @PostMapping("/api/v1/internal-usr-mgmt-svc/pics-user-role/create")
    public ResponseEntity<ResponseWrapper> createPicsUserRole(@RequestBody CreatePicsUserRoleRequest request,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="accName") String accName){
        val result = picsUserRoleService.createPicsUserRole(request, accId);
        return SystemResponseHelper.ok("Create PicsUserRole successfully", result);
    }

    @PostMapping("/api/v1/internal-usr-mgmt-svc/pics-user-role/{id}/update")
    public ResponseEntity<ResponseWrapper> updatePicsUserRole(@RequestBody UpdatePicsUserRoleRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="accName") String accName) throws SystemException {
        request.setId(id);
        val result = picsUserRoleService.updatePicsUserRole(request, accId);
        return SystemResponseHelper.ok("Update PicsUserRole successfully", result);
    }

    @PostMapping("/api/v1/internal-usr-mgmt-svc/pics-user-role/{id}/delete")
    public ResponseEntity<ResponseWrapper> deletePicsUserRole(@RequestBody DeletePicsUserRoleRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="accName") String accName) throws SystemException {
        request.setId(id);
        val result = picsUserRoleService.deletePicsUserRole(request, accId);
        return SystemResponseHelper.ok("Delete PicsUserRole successfully", result);
    }
}