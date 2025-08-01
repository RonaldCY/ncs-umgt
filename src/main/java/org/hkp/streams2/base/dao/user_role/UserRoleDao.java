package org.hkp.streams2.base.dao.user_role;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.model.UserRole;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserRoleDao extends BaseDao<UserRole> {
    public UserRoleDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "UserRoleNS";
    }

    public List<Long> getUserRoleIdList(Long userId) {
        return super.sqlSession.selectList("%s.getUserRole".formatted(getNamespace()),userId);
    }
}