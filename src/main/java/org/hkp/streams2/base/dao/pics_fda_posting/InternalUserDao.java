package org.hkp.streams2.base.dao.pics_fda_posting;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.dto.internal_pics_user.InternalUserPrivilege;
import org.hkp.streams2.base.model.Entity;
import org.hkp.streams2.base.model.InternalPicsUser;
import org.springframework.stereotype.Component;

import java.util.List;

@Mapper
@Component
public class InternalUserDao extends BaseDao<Entity> {

    public InternalUserDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "InternalUserNS";
    }

    public List<InternalUserPrivilege> getUserPrivilegeByAkPost(Long akPost){
        return sqlSession.selectList("%s.getUserPrivilegeByAkPost".formatted(getNamespace()), akPost);
    }

    public InternalPicsUser findUserByUi(String ui){
        return sqlSession.selectOne("%s.findUserByUi".formatted(getNamespace()), ui);
    }
}
