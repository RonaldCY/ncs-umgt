package org.hkp.streams2.base.dao.internal_pics_user;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.criteria.CriteriaMap;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.dto.internal_pics_user.create.CreateUserProfile;
import org.hkp.streams2.base.dto.internal_pics_user.search.InternalNoPicsUserDetailResponse;
import org.hkp.streams2.base.dto.internal_pics_user.search.InternalUserInfo;
import org.hkp.streams2.base.dto.internal_pics_user.search.SearchUserRequest;
import org.hkp.streams2.base.dto.internal_pics_user.search.SrchAllUserResult;
import org.hkp.streams2.base.model.InternalPicsUser;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class InternalPicsUserDao extends BaseDao<InternalPicsUser> {
    public InternalPicsUserDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "InternalPicsUserNS";
    }

    public List<SrchAllUserResult> fetchAllUsers(SearchUserRequest request){
        return this.sqlSession.selectList("%s.fetchAllUsers".formatted(getNamespace()),request);
    }

    public Integer countFetchAllUsers(SearchUserRequest request){
        return this.sqlSession.selectOne("%s.countFetchAllUsers".formatted(getNamespace()),request);
    }

    public void createPicsUser(CreateUserProfile request){
        this.sqlSession.insert("%s.createPicsUser".formatted(getNamespace()),request);
    }

    public Integer getNextSeqValue(){
        return this.sqlSession.selectOne("%s.getNextSeqValue".formatted(getNamespace()));
    }

    public InternalPicsUser findPicsUserById(Long id){
        return this.sqlSession.selectOne("%s.findPicsUserById".formatted(getNamespace()),id);
    }

    public void updPicsUserById(InternalPicsUser request){
        this.sqlSession.update("%s.updPicsUserById".formatted(getNamespace()),request);
    }

    public void delPicsUserById(Long id,String deleteBy){
        Map<String,Object> map= new HashMap<>();
        map.put("id",id);
        map.put("deleteBy",deleteBy);
        this.sqlSession.update("%s.delPicsUserById".formatted(getNamespace()),map);
    }

    public void updCaseRefByUserId(InternalPicsUser request){
        this.sqlSession.update("%s.updCaseRefByUserId".formatted(getNamespace()),request);
    }

    public InternalPicsUser fetchPicsUserByAkPost(String akPost){
        return this.sqlSession.selectOne("%s.fetchPicsUserByAkPost".formatted(getNamespace()),akPost);
    }

    public InternalPicsUser findActiveUserByAPost(Long akPost){
       return this.sqlSession.selectOne("%s.findActiveUserByAPost".formatted(getNamespace()), akPost);
    }

    public InternalNoPicsUserDetailResponse findPicsUserDetailById(Long id){
        return this.sqlSession.selectOne("%s.findPicsUserDetailById".formatted(getNamespace()), id);
    }
    public void updateCaseRefByAkPost(String akPost, String caseRef,String loginType){
        Map param = CriteriaMap.create().add("akPost", akPost).add("caseRef", caseRef).add("updateByType", loginType).toMap();
        this.sqlSession.update("%s.updateCaseRefByAkPost".formatted(getNamespace()), param);
    }
    public InternalPicsUser getInternalPicsUserByUi(String ui){
        return sqlSession.selectOne("%s.getInternalPicsUserByUi".formatted(getNamespace()), ui);
    }
}