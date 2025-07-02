package org.hkp.streams2.base.dao.function;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.model.Function;
import org.springframework.stereotype.Component;

@Component
public class FunctionDao extends BaseDao<Function> {
    public FunctionDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "FunctionNS";
    }
}