package org.hkp.streams2.base.dao.user_status;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.model.UserStatus;
import org.springframework.stereotype.Component;

@Component
public class UserStatusDao extends BaseDao<UserStatus> {
    public UserStatusDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "UserStatusNS";
    }
}