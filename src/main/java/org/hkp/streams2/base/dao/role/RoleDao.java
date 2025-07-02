package org.hkp.streams2.base.dao.role;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.model.Role;
import org.springframework.stereotype.Component;

@Component
public class RoleDao extends BaseDao<Role> {
    public RoleDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "RoleNS";
    }
}