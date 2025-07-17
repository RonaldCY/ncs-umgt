package org.hkp.streams2.base.service;

import lombok.val;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dao.password_history.PasswordHistoryDao;
import org.hkp.streams2.base.dto.password_history.create.CreatePasswordHistoryRequest;
import org.hkp.streams2.base.dto.password_history.create.CreatePasswordHistoryResponse;
import org.hkp.streams2.base.dto.password_history.create.mapper.CreatePasswordHistoryMapper;
import org.hkp.streams2.base.dto.password_history.delete.DeletePasswordHistoryRequest;
import org.hkp.streams2.base.dto.password_history.delete.DeletePasswordHistoryResponse;
import org.hkp.streams2.base.dto.password_history.delete.mapper.DeletePasswordHistoryMapper;
import org.hkp.streams2.base.dto.password_history.search.SearchPasswordHistoryRequest;
import org.hkp.streams2.base.dto.password_history.search.SearchPasswordHistoryResponse;
import org.hkp.streams2.base.dto.password_history.search.mapper.SearchPasswordHistoryMapper;
import org.hkp.streams2.base.dto.password_history.update.UpdatePasswordHistoryRequest;
import org.hkp.streams2.base.dto.password_history.update.UpdatePasswordHistoryResponse;
import org.hkp.streams2.base.dto.password_history.update.mapper.UpdatePasswordHistoryMapper;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.model.PasswordHistory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
@Transactional(rollbackFor = Exception.class)
public class PasswordHistoryService {

    private final Logger logger = LogManager.getLogger(PasswordHistoryService.class);

    @Autowired
    private PasswordHistoryDao dao;

    public SearchPasswordHistoryResponse searchQuery(SearchPasswordHistoryRequest request){
        logger.info("search passwordHistory");

        val result = dao.findByCriteria(request.toMap());
        val count = dao.countByCriteria(request.toMap());

        val dtoList = result.stream().map(SearchPasswordHistoryMapper.INSTANCE::modelToResponse).collect(Collectors.toList());

        logger.info("Done search passwordHistory");
        return new SearchPasswordHistoryResponse(dtoList, count);
    }

    public CreatePasswordHistoryResponse createPasswordHistory(CreatePasswordHistoryRequest request, String userId){
        logger.info("create passwordHistory");

        PasswordHistory passwordHistory = CreatePasswordHistoryMapper.INSTANCE.dtoToModel(request);
        dao.insert(passwordHistory, userId);

        PasswordHistory updated = dao.findById(passwordHistory.getId());

        logger.info("Done create passwordHistory");
        return CreatePasswordHistoryMapper.INSTANCE.modelToResponse(updated);
    }

    public UpdatePasswordHistoryResponse updatePasswordHistory(UpdatePasswordHistoryRequest request, String userId) throws SystemException{
        logger.info("update passwordHistory");

        PasswordHistory passwordHistory = UpdatePasswordHistoryMapper.INSTANCE.dtoToModel(request);
        dao.update(passwordHistory, userId);

        PasswordHistory updated = dao.findById(request.getId());
        logger.info("Done update passwordHistory");

        return UpdatePasswordHistoryMapper.INSTANCE.modelToResponse(updated);
    }

    public DeletePasswordHistoryResponse deletePasswordHistory(DeletePasswordHistoryRequest request, String userId) {
        logger.info("delete passwordHistory");

        PasswordHistory passwordHistory = DeletePasswordHistoryMapper.INSTANCE.dtoToModel(request);
        dao.delete(passwordHistory, userId);

        logger.info("Done delete passwordHistory");
        return DeletePasswordHistoryMapper.INSTANCE.modelToResponse(passwordHistory);
    }

}