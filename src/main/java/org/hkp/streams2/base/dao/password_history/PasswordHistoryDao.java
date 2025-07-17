package org.hkp.streams2.base.dao.password_history;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.model.PasswordHistory;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class PasswordHistoryDao extends BaseDao<PasswordHistory> {
    public PasswordHistoryDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "PasswordHistoryNS";
    }

    public List<PasswordHistory> selectPasswordHistoryById(Map<String,Object> code) {
        return super.sqlSession.selectList("%s.selectPasswordHistoryById".formatted(getNamespace()),code);
    }
}