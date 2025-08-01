package org.hkp.streams2.base.dao.user_group;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.model.UserGroup;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class UserGroupDao extends BaseDao<UserGroup> {
    public UserGroupDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "UserGroupNS";
    }

    public List<UserGroup> getUserGroups(Map<String,Object> request) {
        return super.sqlSession.selectList("%s.getUserGroups".formatted(getNamespace()),request);
    }

    public List<UserGroup> getUserGroupsByUserId(Long request) {
        return super.sqlSession.selectList("%s.getUserGroupsByUserId".formatted(getNamespace()),request);
    }

}