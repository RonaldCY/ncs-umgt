package org.hkp.streams2.base.service;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dao.config_table.ConfigTableDao;
import org.hkp.streams2.base.dto.config_table.create.CreateConfigTableRequest;
import org.hkp.streams2.base.dto.config_table.create.CreateConfigTableResponse;
import org.hkp.streams2.base.dto.config_table.create.mapper.CreateConfigTableMapper;
import org.hkp.streams2.base.dto.config_table.delete.DeleteConfigTableRequest;
import org.hkp.streams2.base.dto.config_table.delete.DeleteConfigTableResponse;
import org.hkp.streams2.base.dto.config_table.delete.mapper.DeleteConfigTableMapper;
import org.hkp.streams2.base.dto.config_table.search.SearchConfigTableRequest;
import org.hkp.streams2.base.dto.config_table.search.SearchConfigTableResponse;
import org.hkp.streams2.base.dto.config_table.search.mapper.SearchConfigTableMapper;
import org.hkp.streams2.base.model.ConfigTable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
@Transactional(rollbackFor = Exception.class)
public class ConfigTableService {

    private final Logger logger = LogManager.getLogger(ConfigTableService.class);

    @Autowired
    private ConfigTableDao dao;

    public SearchConfigTableResponse searchQuery(SearchConfigTableRequest request){
        logger.info("search configTable");

        val result = dao.findByCriteria(request.toMap());
        val count = dao.countByCriteria(request.toMap());

        val dtoList = result.stream().map(SearchConfigTableMapper.INSTANCE::modelToResponse).collect(Collectors.toList());

        logger.info("Done search configTable");
        return new SearchConfigTableResponse(dtoList, count);
    }

    public CreateConfigTableResponse createConfigTable(CreateConfigTableRequest request, String userId){
        logger.info("create configTable");

        ConfigTable configTable = CreateConfigTableMapper.INSTANCE.dtoToModel(request);
        dao.insert(configTable, userId);

        ConfigTable updated = dao.findById(configTable.getId());

        logger.info("Done create configTable");
        return CreateConfigTableMapper.INSTANCE.modelToResponse(updated);
    }

//    public UpdateConfigTableResponse updateConfigTable(UpdateConfigTableRequest request, String userId) throws SystemException{
//        logger.info("update configTable");
//
//        ConfigTable configTable = UpdateConfigTableMapper.INSTANCE.dtoToModel(request);
//        dao.update(configTable, userId);
//
//        ConfigTable updated = dao.findById(request.getId());
//        logger.info("Done update configTable");
//
//        return UpdateConfigTableMapper.INSTANCE.modelToResponse(updated);
//    }

    public DeleteConfigTableResponse deleteConfigTable(DeleteConfigTableRequest request, String userId) {
        logger.info("delete configTable");

        ConfigTable configTable = DeleteConfigTableMapper.INSTANCE.dtoToModel(request);
        dao.delete(configTable, userId);

        logger.info("Done delete configTable");
        return DeleteConfigTableMapper.INSTANCE.modelToResponse(configTable);
    }

}