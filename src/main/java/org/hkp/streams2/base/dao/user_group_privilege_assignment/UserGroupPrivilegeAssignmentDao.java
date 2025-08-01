package org.hkp.streams2.base.dao.user_group_privilege_assignment;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.model.UserGroupPrivilegeAssignment;
import org.springframework.stereotype.Component;

@Component
public class UserGroupPrivilegeAssignmentDao extends BaseDao<UserGroupPrivilegeAssignment> {
    public UserGroupPrivilegeAssignmentDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "UserGroupPrivilegeAssignmentNS";
    }
}