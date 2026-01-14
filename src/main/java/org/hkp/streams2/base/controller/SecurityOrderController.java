package org.hkp.streams2.base.controller;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.response.ResponseWrapper;
import org.hkp.streams2.base.dto.security_order.create.CreateSecurityOrderRequest;
import org.hkp.streams2.base.dto.security_order.search.SearchSecurityOrderRequest;
import org.hkp.streams2.base.dto.security_order.update.UpdateSecurityOrderRequest;
import org.hkp.streams2.base.dto.security_order.delete.DeleteSecurityOrderRequest;
import org.hkp.streams2.base.response.SystemResponseHelper;
import org.hkp.streams2.base.service.SecurityOrderService;
import org.hkp.streams2.base.exception.SystemException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("internal-usr-mgmt-svc")
public class SecurityOrderController {

    private final Logger logger = LogManager.getLogger(SecurityOrderController.class);

    @Autowired
    private SecurityOrderService securityOrderService;


    @GetMapping("/api/v1/security-order/disclaimer")
    public ResponseEntity<ResponseWrapper> getLandingInfo(
            @RequestHeader(value="accUi") String accUi,
            @RequestHeader(value="accId") String accId
            ,@RequestHeader(value="loginType") String loginType){
        val result = securityOrderService.getLandingInfo(accId,loginType);
        return SystemResponseHelper.ok("Get Disclaimer successfully", result);
    }

    @PostMapping("/api/v1/security-order")
    public ResponseEntity<ResponseWrapper> searchSecurityOrder(@RequestBody SearchSecurityOrderRequest request){
        val result  = securityOrderService.searchQuery(request);
        return SystemResponseHelper.ok("Search SecurityOrder successfully", result);
    }

    @PostMapping("/api/v1/security-order/create")
    public ResponseEntity<ResponseWrapper> createSecurityOrder(@RequestBody CreateSecurityOrderRequest request,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="accName") String accName){
        val result = securityOrderService.createSecurityOrder(request, accId);
        return SystemResponseHelper.ok("Create SecurityOrder successfully", result);
    }

    @PostMapping("/api/v1/security-order/{id}/update")
    public ResponseEntity<ResponseWrapper> updateSecurityOrder(@RequestBody UpdateSecurityOrderRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="accName") String accName) throws SystemException {
        request.setId(id);
        val result = securityOrderService.updateSecurityOrder(request, accId);
        return SystemResponseHelper.ok("Update SecurityOrder successfully", result);
    }

    @PostMapping("/api/v1/security-order/{id}/delete")
    public ResponseEntity<ResponseWrapper> deleteSecurityOrder(@RequestBody DeleteSecurityOrderRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="accName") String accName) throws SystemException {
        request.setId(id);
        val result = securityOrderService.deleteSecurityOrder(request, accId);
        return SystemResponseHelper.ok("Delete SecurityOrder successfully", result);
    }
}