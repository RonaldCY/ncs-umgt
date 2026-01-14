package org.hkp.streams2.base.service;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.audit.AuditActionType;
import org.hkp.streams2.base.audit.AuditLoginType;
import org.hkp.streams2.base.audit.AuditTrailApi;
import org.hkp.streams2.base.dto.LabelValueBean;
import org.hkp.streams2.base.dto.function.create.CreateFunctionRequest;
import org.hkp.streams2.base.dto.function.create.CreateFunctionResponse;
import org.hkp.streams2.base.dto.function.create.mapper.CreateFunctionMapper;
import org.hkp.streams2.base.dto.function.search.SearchFunctionRequest;
import org.hkp.streams2.base.dto.function.search.SearchFunctionResponse;
import org.hkp.streams2.base.dto.function.search.mapper.SearchFunctionMapper;
import org.hkp.streams2.base.dto.function.update.UpdateFunctionRequest;
import org.hkp.streams2.base.dto.function.update.UpdateFunctionResponse;
import org.hkp.streams2.base.dto.function.update.mapper.UpdateFunctionMapper;
import org.hkp.streams2.base.dto.function.delete.DeleteFunctionRequest;
import org.hkp.streams2.base.dto.function.delete.DeleteFunctionResponse;
import org.hkp.streams2.base.dto.function.delete.mapper.DeleteFunctionMapper;
import org.hkp.streams2.base.dto.role_function.search.SearchRoleFunctionByTypeList;
import org.hkp.streams2.base.model.Function;
import org.hkp.streams2.base.dao.function.FunctionDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.hkp.streams2.base.exception.SystemException;

import java.util.List;
import java.util.stream.Collectors;
import java.lang.Exception;

@Service
@Transactional(rollbackFor = Exception.class)
public class FunctionService {

    private final Logger logger = LogManager.getLogger(FunctionService.class);

    @Autowired
    private FunctionDao dao;
    @Autowired
    private AuditTrailApi auditTrailApi;
    public List<SearchRoleFunctionByTypeList> getFunction(String functionType, String accId,String loginType){
        logger.info("search function map");

        val result = dao.getFunctionList(functionType);

        auditTrailApi.simpleLog(AuditTrailApi.AuditContext.simpleLogBuilder(
                AuditLoginType.fromValue(loginType),
                accId,
                "",
                "Get Function List",
                AuditActionType.SEARCH.getValue(),
                "Search Role Function List"
        ).build());
        logger.info("Done search function map");
        return result;
    }

    public SearchFunctionResponse searchQuery(SearchFunctionRequest request){
        logger.info("search function");

        val result = dao.findByCriteria(request.toMap());
        val count = dao.countByCriteria(request.toMap());

        val dtoList = result.stream().map(SearchFunctionMapper.INSTANCE::modelToResponse).collect(Collectors.toList());

        logger.info("Done search function");
        return new SearchFunctionResponse(dtoList, count);
    }

    public CreateFunctionResponse createFunction(CreateFunctionRequest request, String userId){
        logger.info("create function");

        Function function = CreateFunctionMapper.INSTANCE.dtoToModel(request);
        dao.insert(function, userId);

        Function updated = dao.findById(function.getId());

        logger.info("Done create function");
        return CreateFunctionMapper.INSTANCE.modelToResponse(updated);
    }

    public UpdateFunctionResponse updateFunction(UpdateFunctionRequest request, String userId) throws SystemException{
        logger.info("update function");

        Function function = UpdateFunctionMapper.INSTANCE.dtoToModel(request);
        dao.update(function, userId);

        Function updated = dao.findById(request.getId());
        logger.info("Done update function");

        return UpdateFunctionMapper.INSTANCE.modelToResponse(updated);
    }

    public DeleteFunctionResponse deleteFunction(DeleteFunctionRequest request, String userId) {
        logger.info("delete function");

        Function function = DeleteFunctionMapper.INSTANCE.dtoToModel(request);
        dao.delete(function, userId);

        logger.info("Done delete function");
        return DeleteFunctionMapper.INSTANCE.modelToResponse(function);
    }

}