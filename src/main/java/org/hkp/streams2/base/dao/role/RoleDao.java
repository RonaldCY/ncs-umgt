package org.hkp.streams2.base.dao.role;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.dto.role.create.CreateRoleAndFunctionRequest;
import org.hkp.streams2.base.dto.role.search.SearchRole;
import org.hkp.streams2.base.dto.role.search.SearchRoleDetailResult;
import org.hkp.streams2.base.dto.role.search.SearchRoleResult;
import org.hkp.streams2.base.dto.role.update.UpdateRoleAndFunctionRequest;
import org.hkp.streams2.base.model.Role;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class RoleDao extends BaseDao<Role> {
    public RoleDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "RoleNS";
    }

    public List<SearchRoleResult> searchRole(SearchRole request) {
        return super.sqlSession.selectList("%s.searchRoleList".formatted(getNamespace()),request);
    }

    public int countSearchRole(SearchRole request) {
        return super.sqlSession.selectOne("%s.countSearchRole".formatted(getNamespace()),request);
    }

    public SearchRoleDetailResult getRoleDetailResult(Long id){
        return super.sqlSession.selectOne("%s.getRoleDetail".formatted(getNamespace()),id);
    }

    public int getRoleName(UpdateRoleAndFunctionRequest role) {
        return super.sqlSession.selectOne("%s.getRoleName".formatted(getNamespace()),role);
    }

    public int getRoleType(UpdateRoleAndFunctionRequest role) {
        return super.sqlSession.selectOne("%s.getRoleType".formatted(getNamespace()),role);
    }

    public List<Role> searchSelectRoleList(SearchRole request) {
        return super.sqlSession.selectList("%s.searchSelectRoleList".formatted(getNamespace()),request);
    }

    public int countSearchSelectRoleList(SearchRole request) {
        return super.sqlSession.selectOne("%s.countSearchSelectRoleList".formatted(getNamespace()),request);
    }

    public List<String> selectRolesByRoleIds(List<String> roleIds){
        Map<String, Object> map = new HashMap<>();
        map.put("roleIds",roleIds);
        return this.sqlSession.selectList("%s.selectRolesByIds".formatted(getNamespace()),map);
    }
}