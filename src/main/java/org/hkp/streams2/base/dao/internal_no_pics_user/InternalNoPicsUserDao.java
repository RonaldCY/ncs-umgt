package org.hkp.streams2.base.dao.internal_no_pics_user;

import lombok.val;
import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.criteria.CriteriaMap;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.dto.internal_no_pics_user.search.SearchNoPicsUserRequest;
import org.hkp.streams2.base.dto.internal_no_pics_user.search.SearchNoPicsUserResponse;
import org.hkp.streams2.base.dto.internal_no_pics_user.update.InternalNoPicsUserPrivilege;
import org.hkp.streams2.base.dto.internal_pics_user.search.InternalUserInfo;
import org.hkp.streams2.base.model.InternalNoPicsUser;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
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

    public List<SearchNoPicsUserResponse> searchInternalNoPics(SearchNoPicsUserRequest request){
        return this.sqlSession.selectList("%s.searchInternalNoPics".formatted(getNamespace()),request);
    }

    public Integer countInternalNoPics(SearchNoPicsUserRequest request){
        return this.sqlSession.selectOne("%s.countInternalNoPics".formatted(getNamespace()),request);
    }

    public InternalNoPicsUser findNoPicsUserById(Long id){
        return this.sqlSession.selectOne("%s.findNoPicsUserById".formatted(getNamespace()),id);
    }

    public void updNoPicsUserById(InternalNoPicsUser request){
        this.sqlSession.update("%s.updNoPicsUserById".formatted(getNamespace()),request);
    }

    public void delNoPicsUser(Long id,String deleteBy,String deleteByType){
        Map<String,Object> map= new HashMap<>();
        map.put("id",id);
        map.put("deleteBy",deleteBy);
        map.put("deleteByType",deleteByType);
        this.sqlSession.update("%s.delNoPicsUser".formatted(getNamespace()),map);
    }

    public Boolean checkIsUiExists(String officerUi){
        return this.sqlSession.selectOne("%s.isUsernameExists".formatted(getNamespace()),officerUi);
    }

    public InternalNoPicsUser findByUi(String ui){
        return sqlSession.selectOne("%s.findByUi".formatted(getNamespace()), ui);
    }

    public void updateCaseReferenceByNonPicsUserId(Long internalNoPicsUserId, String caseRef,String loginType){
        Map param = CriteriaMap.create().add("internalNoPicsUserId", internalNoPicsUserId).add("caseRef", caseRef).add("updateBy", internalNoPicsUserId).add("updateByType", loginType).toMap();
        sqlSession.update("%s.updateCaseReferenceByNonPicsUserId".formatted(getNamespace()), param);
    }

    public void updateOtp(Long internalNoPicsUserId, String otp){
        val param = CriteriaMap.create().add("internalNoPicsUserId", internalNoPicsUserId).add("otp", otp).toMap();
        sqlSession.update("%s.updateOtp".formatted(getNamespace()), param);
    }

    public LocalDateTime getCurrentTime(){
        return sqlSession.selectOne("%s.getCurrentTime".formatted(getNamespace()));
    }

    public List<InternalNoPicsUserPrivilege> getNoPicsUserPrivilegeByUi(String ui) {
        return sqlSession.selectList("%s.getNoPicsUserPrivilegeByUi".formatted(getNamespace()), ui);
    }

    public int countByEmail(String email){
        return  this.sqlSession.selectOne("%s.countByFieldEmail".formatted(getNamespace()),email);
    }

    public int countByEmailAndIdNot(String email, Long id){
        Map<String,Object> map= new HashMap<>();
        map.put("email",email);
        map.put("id",id);
        return  this.sqlSession.selectOne("%s.countByEmailAndIdNot".formatted(getNamespace()),map);
    }



    public InternalNoPicsUser getInternalNoPicsUserByUi(String ui){
        return sqlSession.selectOne("%s.getInternalNoPicsUserByUi".formatted(getNamespace()), ui);
    }

    public void updNoPicsUserById(InternalUserInfo request){
        this.sqlSession.update("%s.updNoPicsUserById".formatted(getNamespace()),request);
    }
}