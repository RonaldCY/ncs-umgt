package org.hkp.streams2.base.dao.transaction_log;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.model.TransactionLog;
import org.springframework.stereotype.Component;

@Component
public class TransactionLogDao extends BaseDao<TransactionLog> {
    public TransactionLogDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "TransactionLogNS";
    }


    public String loadCaseRefForInternalPics(String accId) {
        return super.sqlSession.selectOne("%s.loadCaseRefForInternalPics".formatted(getNamespace()), accId);
    }

    public String loadCaseRefForInternalNonPics(String accId) {
        return super.sqlSession.selectOne("%s.loadCaseRefForInternalNonPics".formatted(getNamespace()), accId);
    }
}