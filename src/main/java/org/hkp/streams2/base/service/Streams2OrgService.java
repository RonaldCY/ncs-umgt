package org.hkp.streams2.base.service;

import lombok.SneakyThrows;
import lombok.val;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.audit.AuditActionType;
import org.hkp.streams2.base.audit.AuditLoginType;
import org.hkp.streams2.base.audit.AuditTrailApi;
import org.hkp.streams2.base.dto.LabelValueBean;
import org.hkp.streams2.base.dto.SearchResponse;
import org.hkp.streams2.base.dto.streams2_org.create.CreateStreams2OrgRequest;
import org.hkp.streams2.base.dto.streams2_org.create.CreateStreams2OrgResponse;
import org.hkp.streams2.base.dto.streams2_org.create.mapper.CreateStreams2OrgMapper;
import org.hkp.streams2.base.dto.streams2_org.search.SearchStreams2OrgRequest;
import org.hkp.streams2.base.dto.streams2_org.search.SearchStreams2OrgResponse;
import org.hkp.streams2.base.dto.streams2_org.search.SearchStreamsOrgRequest;
import org.hkp.streams2.base.dto.streams2_org.search.mapper.SearchStreams2OrgMapper;
import org.hkp.streams2.base.dto.streams2_org.update.UpdateStreams2OrgRequest;
import org.hkp.streams2.base.dto.streams2_org.update.UpdateStreams2OrgResponse;
import org.hkp.streams2.base.dto.streams2_org.update.mapper.UpdateStreams2OrgMapper;
import org.hkp.streams2.base.dto.streams2_org.delete.DeleteStreams2OrgRequest;
import org.hkp.streams2.base.dto.streams2_org.delete.DeleteStreams2OrgResponse;
import org.hkp.streams2.base.dto.streams2_org.delete.mapper.DeleteStreams2OrgMapper;
import org.hkp.streams2.base.model.Streams2Org;
import org.hkp.streams2.base.dao.streams2_org.Streams2OrgDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.hkp.streams2.base.exception.SystemException;

import java.util.List;
import java.util.stream.Collectors;
import java.lang.Exception;

@Service
@Transactional(rollbackFor = Exception.class)
public class Streams2OrgService {

    private final Logger logger = LogManager.getLogger(Streams2OrgService.class);

    @Autowired
    private Streams2OrgDao dao;

    @Autowired
    private AuditTrailApi auditTrailApi;
    public SearchResponse<Streams2Org> searchStreamsOrg(SearchStreamsOrgRequest request, String accId, String loginType){
        logger.info("search streams org");

        val result = dao.searchStreamsOrg(request);
        val count = dao.countSearchStreamsOrg(request);

        auditTrailApi.simpleLog(AuditTrailApi.AuditContext.simpleLogBuilder(
                AuditLoginType.fromValue(loginType),
                accId,
                "",
                "Search Streams Organisation",
                AuditActionType.SEARCH.getValue(),
                "Search Criteria Request \n" + request.toMap()
        ).build());

        logger.info("Done search streams org");
        return new SearchResponse<>(result, count);
    }

    public Streams2Org loadStreamsOrgDetail(Long id, String accId, String loginType, String action){
        logger.info("create streams2 Org detail");

        if(action.equals("view")) {
            auditTrailApi.simpleLog(AuditTrailApi.AuditContext.simpleLogBuilder(
                    AuditLoginType.fromValue(loginType),
                    accId,
                    "",
                    "View Streams Organisation By Id",
                    "VIEW",
                    "View Streams Organisation By Id"
            ).build(), id.toString());
        }

        return dao.findById(id);
    }

    public SearchStreams2OrgResponse searchQuery(SearchStreams2OrgRequest request){
        logger.info("search streams2Org");

        val result = dao.findByCriteria(request.toMap());
        val count = dao.countByCriteria(request.toMap());

        val dtoList = result.stream().map(SearchStreams2OrgMapper.INSTANCE::modelToResponse).collect(Collectors.toList());

        logger.info("Done search streams2Org");
        return new SearchStreams2OrgResponse(dtoList, count);
    }

    public CreateStreams2OrgResponse createStreams2Org(CreateStreams2OrgRequest request, String userId, String loginType) throws SystemException {
        logger.info("create streams2Org");

        if(StringUtils.isNotBlank(request.getName()) && StringUtils.isNotBlank(request.getIndustryCategory())){
            boolean organisation = dao.checkDuplicateUserOrganisation(null,request.getName(), request.getIndustryCategory());
            if(organisation) throw new SystemException("Industrial Category and Organisation name already exist",null);
        }

        Streams2Org streams2Org = CreateStreams2OrgMapper.INSTANCE.dtoToModel(request);
        dao.insert(streams2Org, userId);

        Streams2Org updated = dao.findById(streams2Org.getId());

        String functionName = "Create Streams Organisation";
        String action = "CREATE";
        String description = "Create Streams Organisation";
        auditTrailApi.dataLog(
                AuditTrailApi.AuditContext.dataLogBuilder(
                        AuditLoginType.fromValue(loginType),
                        userId,
                        null,
                        functionName,
                        action,
                        description,
                        null,
                        request).build()
        );

        logger.info("Done create streams2Org");
        return CreateStreams2OrgMapper.INSTANCE.modelToResponse(updated);
    }

    public UpdateStreams2OrgResponse updateStreams2Org(UpdateStreams2OrgRequest request, String userId, String loginType) throws SystemException{
        logger.info("update streams2Org");
        Streams2Org streams2OrgOld = dao.findById(request.getId());

        if(StringUtils.isNotBlank(request.getName()) && StringUtils.isNotBlank(request.getIndustryCategory())){
            boolean organisation = dao.checkDuplicateUserOrganisation(request.getId(), request.getName(), request.getIndustryCategory());
            if(organisation) throw new SystemException("Industrial Category and Organisation name already exist",null);
        }

        Streams2Org streams2Org = UpdateStreams2OrgMapper.INSTANCE.dtoToModel(request);
        dao.update(streams2Org, userId);

        String functionName = "Update Streams Organisation";
        String action = "UPDATE";
        String description = "Update Streams Organisation";
        auditTrailApi.dataLog(
                AuditTrailApi.AuditContext.dataLogBuilder(
                        AuditLoginType.fromValue(loginType),
                        userId,
                        null,
                        functionName,
                        action,
                        description,
                        streams2OrgOld,
                        request).build()
        );

        Streams2Org updated = dao.findById(request.getId());
        logger.info("Done update streams2Org");

        return UpdateStreams2OrgMapper.INSTANCE.modelToResponse(updated);
    }

    public DeleteStreams2OrgResponse deleteStreams2Org(DeleteStreams2OrgRequest request, String userId, String loginType) {
        logger.info("delete streams2Org");

        Streams2Org streams2Org = DeleteStreams2OrgMapper.INSTANCE.dtoToModel(request);
        dao.delete(streams2Org, userId);

        auditTrailApi.simpleLog(AuditTrailApi.AuditContext.simpleLogBuilder(
                AuditLoginType.fromValue(loginType),
                userId,
                "",
                "Delete Streams Organisation",
                "DELETE",
                "Delete Streams Organisation"
        ).build(), request.getId().toString());

        logger.info("Done delete streams2Org");
        return DeleteStreams2OrgMapper.INSTANCE.modelToResponse(streams2Org);
    }

    public List<LabelValueBean> getIndustryCategoryMap() {
        return dao.getIndustryCategoryMap();
    }

    public Streams2Org getStreamsOrgByInstitutionId(Long institutionId){
        logger.info("create streams2 Org detail");

        return dao.findStreamsOrgByInstitutionId(institutionId);
    }
}