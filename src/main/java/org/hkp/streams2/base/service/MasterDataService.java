package org.hkp.streams2.base.service;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dao.master_data.MasterDataDao;
import org.hkp.streams2.base.dto.LabelValueBean;
import org.hkp.streams2.base.dto.master_data.create.CreateMasterDataRequest;
import org.hkp.streams2.base.dto.master_data.create.CreateMasterDataResponse;
import org.hkp.streams2.base.dto.master_data.create.mapper.CreateMasterDataMapper;
import org.hkp.streams2.base.dto.master_data.delete.DeleteMasterDataRequest;
import org.hkp.streams2.base.dto.master_data.delete.DeleteMasterDataResponse;
import org.hkp.streams2.base.dto.master_data.delete.mapper.DeleteMasterDataMapper;
import org.hkp.streams2.base.dto.master_data.search.SearchMasterDataRequest;
import org.hkp.streams2.base.dto.master_data.search.SearchMasterDataResponse;
import org.hkp.streams2.base.dto.master_data.search.mapper.SearchMasterDataMapper;
import org.hkp.streams2.base.dto.master_data.update.UpdateMasterDataRequest;
import org.hkp.streams2.base.dto.master_data.update.UpdateMasterDataResponse;
import org.hkp.streams2.base.dto.master_data.update.mapper.UpdateMasterDataMapper;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.model.MasterData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(rollbackFor = Exception.class)
public class MasterDataService {

    private final Logger logger = LogManager.getLogger(MasterDataService.class);

    @Autowired
    private MasterDataDao dao;

    public SearchMasterDataResponse searchQuery(SearchMasterDataRequest request){
        logger.info("search masterData");

        val result = dao.findByCriteria(request.toMap());
        val count = dao.countByCriteria(request.toMap());

        val dtoList = result.stream().map(SearchMasterDataMapper.INSTANCE::modelToResponse).collect(Collectors.toList());

        logger.info("Done search masterData");
        return new SearchMasterDataResponse(dtoList, count);
    }

    public CreateMasterDataResponse createMasterData(CreateMasterDataRequest request, String userId){
        logger.info("create masterData");

        MasterData masterData = CreateMasterDataMapper.INSTANCE.dtoToModel(request);
        dao.insert(masterData, userId);

        MasterData updated = dao.findById(masterData.getId());

        logger.info("Done create masterData");
        return CreateMasterDataMapper.INSTANCE.modelToResponse(updated);
    }

    public UpdateMasterDataResponse updateMasterData(UpdateMasterDataRequest request, String userId) throws SystemException{
        logger.info("update masterData");

        MasterData masterData = UpdateMasterDataMapper.INSTANCE.dtoToModel(request);
        dao.update(masterData, userId);

        MasterData updated = dao.findById(request.getId());
        logger.info("Done update masterData");

        return UpdateMasterDataMapper.INSTANCE.modelToResponse(updated);
    }

    public DeleteMasterDataResponse deleteMasterData(DeleteMasterDataRequest request, String userId) {
        logger.info("delete masterData");

        MasterData masterData = DeleteMasterDataMapper.INSTANCE.dtoToModel(request);
        dao.delete(masterData, userId);

        logger.info("Done delete masterData");
        return DeleteMasterDataMapper.INSTANCE.modelToResponse(masterData);
    }

    public List<MasterData> getCorporateListByCorpId(String corpId) {
        return dao.getCorporateListByCorpId(corpId);
    }

    public List<LabelValueBean> getBankMap() {
        return dao.getBankMap();
    }
}