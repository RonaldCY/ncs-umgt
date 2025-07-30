package org.hkp.streams2.base.dao.staff_user_role;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.model.StaffUserRole;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StaffUserRoleDao extends BaseDao<StaffUserRole> {
    public StaffUserRoleDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "StaffUserRoleNS";
    }

    public List<Long> getStaffUserRole(Long userId) {
        return super.sqlSession.selectList("%s.getStaffUserRole".formatted(getNamespace()),userId);
    }
}