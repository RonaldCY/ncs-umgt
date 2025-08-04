package org.hkp.streams2.base.dao.user_group_assignment;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.model.UserGroupAssignment;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class UserGroupAssignmentDao extends BaseDao<UserGroupAssignment> {
    public UserGroupAssignmentDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "UserGroupAssignmentNS";
    }


    public List<UserGroupAssignment> selectUserGroupAssignmentListByUserId(Long userId) {
        return super.sqlSession.selectList("%s.selectUserGroupAssignmentListByUserId".formatted(getNamespace()),userId);
    }

    public void logicallyDeleteUserGroupAssignmentForInternal(Map<String,Object> request) {
        super.sqlSession.update("%s.logicallyDeleteUserGroupAssignmentForInternal".formatted(getNamespace()), request);
    }

}