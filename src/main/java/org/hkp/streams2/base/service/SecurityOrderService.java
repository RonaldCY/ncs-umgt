package org.hkp.streams2.base.service;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.audit.AuditLoginType;
import org.hkp.streams2.base.audit.AuditTrailApi;
import org.hkp.streams2.base.dto.security_order.create.CreateSecurityOrderRequest;
import org.hkp.streams2.base.dto.security_order.create.CreateSecurityOrderResponse;
import org.hkp.streams2.base.dto.security_order.create.mapper.CreateSecurityOrderMapper;
import org.hkp.streams2.base.dto.security_order.search.SearchSecurityOrderDTO;
import org.hkp.streams2.base.dto.security_order.search.SearchSecurityOrderRequest;
import org.hkp.streams2.base.dto.security_order.search.SearchSecurityOrderResponse;
import org.hkp.streams2.base.dto.security_order.search.mapper.SearchSecurityOrderMapper;
import org.hkp.streams2.base.dto.security_order.update.UpdateSecurityOrderRequest;
import org.hkp.streams2.base.dto.security_order.update.UpdateSecurityOrderResponse;
import org.hkp.streams2.base.dto.security_order.update.mapper.UpdateSecurityOrderMapper;
import org.hkp.streams2.base.dto.security_order.delete.DeleteSecurityOrderRequest;
import org.hkp.streams2.base.dto.security_order.delete.DeleteSecurityOrderResponse;
import org.hkp.streams2.base.dto.security_order.delete.mapper.DeleteSecurityOrderMapper;
import org.hkp.streams2.base.model.SecurityOrder;
import org.hkp.streams2.base.dao.security_order.SecurityOrderDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.hkp.streams2.base.exception.SystemException;

import java.util.List;
import java.util.stream.Collectors;
import java.lang.Exception;

@Service
@Transactional(rollbackFor = Exception.class)
public class SecurityOrderService {

    private final Logger logger = LogManager.getLogger(SecurityOrderService.class);

    @Autowired
    private SecurityOrderDao dao;
    @Autowired
    private AuditTrailApi auditTrailApi;
    public SearchSecurityOrderResponse searchQuery(SearchSecurityOrderRequest request){
        logger.info("search securityOrder");

        val result = dao.findByCriteria(request.toMap());
        val count = dao.countByCriteria(request.toMap());

        val dtoList = result.stream().map(SearchSecurityOrderMapper.INSTANCE::modelToResponse).collect(Collectors.toList());

        logger.info("Done search securityOrder");
        return new SearchSecurityOrderResponse(dtoList, count);
    }

    public CreateSecurityOrderResponse createSecurityOrder(CreateSecurityOrderRequest request, String userId){
        logger.info("create securityOrder");

        SecurityOrder securityOrder = CreateSecurityOrderMapper.INSTANCE.dtoToModel(request);
        dao.insert(securityOrder, userId);

        SecurityOrder updated = dao.findById(securityOrder.getId());

        logger.info("Done create securityOrder");
        return CreateSecurityOrderMapper.INSTANCE.modelToResponse(updated);
    }

    public UpdateSecurityOrderResponse updateSecurityOrder(UpdateSecurityOrderRequest request, String userId) throws SystemException{
        logger.info("update securityOrder");

        SecurityOrder securityOrder = UpdateSecurityOrderMapper.INSTANCE.dtoToModel(request);
        dao.update(securityOrder, userId);

        SecurityOrder updated = dao.findById(request.getId());
        logger.info("Done update securityOrder");

        return UpdateSecurityOrderMapper.INSTANCE.modelToResponse(updated);
    }

    public DeleteSecurityOrderResponse deleteSecurityOrder(DeleteSecurityOrderRequest request, String userId) {
        logger.info("delete securityOrder");

        SecurityOrder securityOrder = DeleteSecurityOrderMapper.INSTANCE.dtoToModel(request);
        dao.delete(securityOrder, userId);

        logger.info("Done delete securityOrder");
        return DeleteSecurityOrderMapper.INSTANCE.modelToResponse(securityOrder);
    }

    public SearchSecurityOrderDTO getLandingInfo(String accId, String loginType) {
        logger.info("Start get landing info");

        val landingInfo = dao.getLandingInfo();

        auditTrailApi.simpleLog(AuditTrailApi.AuditContext.simpleLogBuilder(
                AuditLoginType.fromValue(loginType),
                accId,
                "",
                "Landing Disclaimer",
                "VIEW",
                "Landing Disclaimer"
        ).build(), accId);

        logger.info("Done get landing info");
        return landingInfo;
    }
}