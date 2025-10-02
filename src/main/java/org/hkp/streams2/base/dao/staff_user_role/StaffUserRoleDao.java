package org.hkp.streams2.base.dao.staff_user_role;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.dto.role.search.SearchRole;
import org.hkp.streams2.base.model.Role;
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

    public List<Role> searchStaffRoleList(SearchRole request) {
        return super.sqlSession.selectList("%s.searchStaffRoleList".formatted(getNamespace()),request);
    }

    public int countSearchStaffRoleList(SearchRole request) {
        return super.sqlSession.selectOne("%s.countSearchStaffRoleList".formatted(getNamespace()),request);
    }
}