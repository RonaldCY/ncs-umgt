package org.hkp.streams2.base.dao.internal_no_pics_user;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.dto.internal_pics_user.create.CreateUserProfile;
import org.hkp.streams2.base.dto.internal_pics_user.search.InternalUserInfo;
import org.hkp.streams2.base.model.InternalNoPicsUser;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class InternalNoPicsUserDao extends BaseDao<InternalNoPicsUser> {
    public InternalNoPicsUserDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "InternalNoPicsUserNS";
    }

    public void createNoPicsUser(CreateUserProfile request){
        this.sqlSession.insert("%s.createNoPicsUser".formatted(getNamespace()),request);
    }

    public Integer getNextSeqValue(){
       return this.sqlSession.selectOne("%s.getNextSeqValue".formatted(getNamespace()));
    }

    public InternalUserInfo findNoPicsUserById(Long id){
        return this.sqlSession.selectOne("%s.findNoPicsUserById".formatted(getNamespace()),id);
    }

    public void updNoPicsUserById(InternalUserInfo request){
        this.sqlSession.update("%s.updNoPicsUserById".formatted(getNamespace()),request);
    }

    public void delNoPicsUser(Long id,String deleteBy){
        Map<String,Object> map= new HashMap<>();
        map.put("id",id);
        map.put("deleteBy",deleteBy);
        this.sqlSession.update("%s.delNoPicsUser".formatted(getNamespace()),map);
    }

    public InternalNoPicsUser findByUi(String ui){
        return sqlSession.selectOne("%s.findByUi".formatted(getNamespace()), ui);
    }
}