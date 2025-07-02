package org.hkp.streams2.base.dao.role_function;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.model.RoleFunction;
import org.springframework.stereotype.Component;

@Component
public class RoleFunctionDao extends BaseDao<RoleFunction> {
    public RoleFunctionDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "RoleFunctionNS";
    }
}