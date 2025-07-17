package org.hkp.streams2.base.dao.no_pics_user_role;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.dto.internal_pics_user.create.CreateUserProfileReq;
import org.hkp.streams2.base.dto.internal_pics_user.search.InternalUserInfo;
import org.hkp.streams2.base.model.NoPicsUserRole;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class NoPicsUserRoleDao extends BaseDao<NoPicsUserRole> {
    public NoPicsUserRoleDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "NoPicsUserRoleNS";
    }

    public void batchInsertNoPicsUserRoles(CreateUserProfileReq request,String createBy){
        Map<String,Object> map= new HashMap<>();
        map.put("roleIdList",request.getRoleIdList());
        map.put("userInfo",request.getUserInfo());
        map.put("createBy",createBy);
        this.sqlSession.insert("%s.batchInsertNoPicsUserRoles".formatted(getNamespace()),map);
    }

    public List<String> findNoPicsUserRoles(Integer seqNo){
        return  this.sqlSession.selectList("%s.findNoPicsUserRoles".formatted(getNamespace()),seqNo);
    }

    public void delNoPicsUserRoles(List<String> roleIdList,Integer seqNo, String deleteBy){
        Map<String,Object> map= new HashMap<>();
        map.put("roleIdList",roleIdList);
        map.put("seqNo",seqNo);
        map.put("deleteBy",deleteBy);
        this.sqlSession.update("%s.delNoPicsUserRoles".formatted(getNamespace()),map);
    }

    public List<Integer> getIdsByUserRoleInfo(List<String> roleIdList,Integer seqNo){
        Map<String,Object> map= new HashMap<>();
        map.put("roleIdList",roleIdList);
        map.put("seqNo",seqNo);
        return  this.sqlSession.selectList("%s.getIdsByUserRoleInfo".formatted(getNamespace()));
    }

    public void addNoPicsUserRoles(List<String> roleIdList, Integer seqNo, String createBy){
        Map<String,Object> map= new HashMap<>();
        map.put("roleIdList",roleIdList);
        map.put("seqNo",seqNo);
        map.put("createBy",createBy);
        this.sqlSession.insert("%s.addNoPicsUserRoles".formatted(getNamespace()),map);
    }

    public void moveAllRolesOfNoPicsUser(InternalUserInfo noPicsUser, String deleteBy){
        Map<String,Object> map= new HashMap<>();
        map.put("noPicsUser",noPicsUser);
        map.put("deleteBy",deleteBy);
        this.sqlSession.update("%s.moveAllRolesOfNoPicsUser".formatted(getNamespace()),map);
    }

}