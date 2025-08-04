package org.hkp.streams2.base.dao.role_function;

import lombok.val;
import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.criteria.CriteriaMap;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.model.RoleFunction;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class RoleFunctionDao extends BaseDao<RoleFunction> {
    public RoleFunctionDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "RoleFunctionNS";
    }

    public void deleteByRoleId(String deleteBy,Long roleId){
        Map<String, Object> map = Map.of("deleteBy", deleteBy, "roleId", roleId);
        this.sqlSession.update("%s.deleteByRoleId".formatted(getNamespace()), map);
    }

    public void updateRoleFunction(RoleFunction roleFunction,String accId) {
        roleFunction.setUpdateBy(accId);
        this.sqlSession.update("%s.updateRoleFunction".formatted(getNamespace()), roleFunction);
    }
}