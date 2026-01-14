package org.hkp.streams2.base.controller;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.response.ResponseWrapper;
import org.hkp.streams2.base.dto.function.create.CreateFunctionRequest;
import org.hkp.streams2.base.dto.function.search.SearchFunctionRequest;
import org.hkp.streams2.base.dto.function.update.UpdateFunctionRequest;
import org.hkp.streams2.base.dto.function.delete.DeleteFunctionRequest;
import org.hkp.streams2.base.response.SystemResponseHelper;
import org.hkp.streams2.base.service.FunctionService;
import org.hkp.streams2.base.exception.SystemException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("internal-usr-mgmt-svc")
public class FunctionController {

    private final Logger logger = LogManager.getLogger(FunctionController.class);

    @Autowired
    private FunctionService functionService;

    @GetMapping("/api/v1/user-management-svc/function/get-function-map/{functionType}")
    public ResponseEntity<ResponseWrapper> getFunction(@PathVariable("functionType") String functionType,
                                                       @RequestHeader(value="accUi") String accUi,
                                                       @RequestHeader(value="accId") String accId
                                                        ,@RequestHeader(value="loginType") String loginType){
        val result  = functionService.getFunction(functionType,accId,loginType);
        return SystemResponseHelper.ok("Search Function Map successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/function")
    public ResponseEntity<ResponseWrapper> searchFunction(@RequestBody SearchFunctionRequest request){
        val result  = functionService.searchQuery(request);
        return SystemResponseHelper.ok("Search Function successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/function/create")
    public ResponseEntity<ResponseWrapper> createFunction(@RequestBody CreateFunctionRequest request,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType){
        val result = functionService.createFunction(request, accId);
        return SystemResponseHelper.ok("Create Function successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/function/{id}/update")
    public ResponseEntity<ResponseWrapper> updateFunction(@RequestBody UpdateFunctionRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType) throws SystemException {
        request.setId(id);
        val result = functionService.updateFunction(request, accId);
        return SystemResponseHelper.ok("Update Function successfully", result);
    }

    @PostMapping("/api/v1/user-management-svc/function/{id}/delete")
    public ResponseEntity<ResponseWrapper> deleteFunction(@RequestBody DeleteFunctionRequest request, @PathVariable("id") Long id,
                                                               @RequestHeader(value="accUi") String accUi,
                                                               @RequestHeader(value="accId") String accId,
                                                               @RequestHeader(value="loginType") String loginType) throws SystemException {
        request.setId(id);
        val result = functionService.deleteFunction(request, accId);
        return SystemResponseHelper.ok("Delete Function successfully", result);
    }
}