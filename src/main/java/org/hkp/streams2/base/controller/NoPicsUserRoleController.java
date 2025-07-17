package org.hkp.streams2.base.controller;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dto.no_pics_user_role.create.CreateNoPicsUserRoleRequest;
import org.hkp.streams2.base.dto.no_pics_user_role.delete.DeleteNoPicsUserRoleRequest;
import org.hkp.streams2.base.dto.no_pics_user_role.search.SearchNoPicsUserRoleRequest;
import org.hkp.streams2.base.dto.no_pics_user_role.update.UpdateNoPicsUserRoleRequest;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.response.ResponseWrapper;
import org.hkp.streams2.base.response.SystemResponseHelper;
import org.hkp.streams2.base.service.NoPicsUserRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class NoPicsUserRoleController {

    private final Logger logger = LogManager.getLogger(NoPicsUserRoleController.class);

    @Autowired
    private NoPicsUserRoleService noPicsUserRoleService;


    @PostMapping("/api/v1/internal-usr-mgmt-svc/no-pics-user-role")
    public ResponseEntity<ResponseWrapper> searchNoPicsUserRole(@RequestBody SearchNoPicsUserRoleRequest request){
        val result  = noPicsUserRoleService.searchQuery(request);
        return SystemResponseHelper.ok("Search NoPicsUserRole successfully", result);
    }

    @PostMapping("/api/v1/internal-usr-mgmt-svc/no-pics-user-role/create")
    public ResponseEntity<ResponseWrapper> createNoPicsUserRole(@RequestBody CreateNoPicsUserRoleRequest request,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="accName") String accName){
        val result = noPicsUserRoleService.createNoPicsUserRole(request, accId);
        return SystemResponseHelper.ok("Create NoPicsUserRole successfully", result);
    }

    @PostMapping("/api/v1/internal-usr-mgmt-svc/no-pics-user-role/{id}/update")
    public ResponseEntity<ResponseWrapper> updateNoPicsUserRole(@RequestBody UpdateNoPicsUserRoleRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="accName") String accName) throws SystemException {
        request.setId(id);
        val result = noPicsUserRoleService.updateNoPicsUserRole(request, accId);
        return SystemResponseHelper.ok("Update NoPicsUserRole successfully", result);
    }

    @PostMapping("/api/v1/internal-usr-mgmt-svc/no-pics-user-role/{id}/delete")
    public ResponseEntity<ResponseWrapper> deleteNoPicsUserRole(@RequestBody DeleteNoPicsUserRoleRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="accName") String accName) throws SystemException {
        request.setId(id);
        val result = noPicsUserRoleService.deleteNoPicsUserRole(request, accId);
        return SystemResponseHelper.ok("Delete NoPicsUserRole successfully", result);
    }
}