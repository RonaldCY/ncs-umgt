package org.hkp.streams2.base.dao.pics_user_role;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.dto.internal_pics_user.create.CreateUserProfileReq;
import org.hkp.streams2.base.dto.internal_pics_user.search.InternalNoPicsUserDetailResponse;
import org.hkp.streams2.base.dto.internal_pics_user.search.InternalUserInfo;
import org.hkp.streams2.base.model.InternalPicsUser;
import org.hkp.streams2.base.model.PicsUserRole;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class PicsUserRoleDao extends BaseDao<PicsUserRole> {
    public PicsUserRoleDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "PicsUserRoleNS";
    }

    public void batchInsertPicsUserRole(CreateUserProfileReq request,String createBy){
        Map<String,Object> map= new HashMap<>();
        map.put("userInfo",request.getUserInfo());
        map.put("roleIdList",request.getRoleIdList());
        map.put("createBy",createBy);
        this.sqlSession.insert("%s.batchInsertPicsUserRole".formatted(getNamespace()),map);
    }

    public List<Long> findPicsUserRoles(Long picsUserId){
        return  this.sqlSession.selectList("%s.findPicsUserRoles".formatted(getNamespace()),picsUserId);
    }

    public void delPicsUserRoles(List<Long> roleIdList,InternalPicsUser userInfo,String deleteBy){
        Map<String,Object> map= new HashMap<>();
        map.put("roleIdList",roleIdList);
        map.put("userInfo",userInfo);
        map.put("deleteBy",deleteBy);
        this.sqlSession.update("%s.delPicsUserRoles".formatted(getNamespace()),map);
    }

    public void updatePicsUserRoles(List<PicsUserRole> picsUserRoles,InternalPicsUser userInfo, String updateBy){
        Map<String,Object> map= new HashMap<>();
        map.put("picsUserRoles",picsUserRoles);
        map.put("userInfo",userInfo);
        map.put("updateBy",updateBy);
        this.sqlSession.update("%s.updatePicsUserRoles".formatted(getNamespace()),map);
    }

    public List<PicsUserRole> getPicsUserRolesByAkPost(List<Long> roleIdList,InternalPicsUser userInfo){
        Map<String,Object> map= new HashMap<>();
        map.put("roleIdList",roleIdList);
        map.put("userInfo",userInfo);
        return  this.sqlSession.selectList("%s.getPicsUserRolesByAkPost".formatted(getNamespace()),map);
    }

    public void addPicsUserRoles(List<Long> roleIdList, InternalPicsUser userInfo, String createBy){
        Map<String,Object> map= new HashMap<>();
        map.put("roleIdList",roleIdList);
        map.put("userInfo",userInfo);
        map.put("createBy",createBy);
        this.sqlSession.insert("%s.batchInsertPicsUserRole".formatted(getNamespace()),map);
    }

    public void moveAllRolesOfPicsUser(InternalPicsUser userInfo,String deleteBy){
        Map<String,Object> map= new HashMap<>();
        map.put("userInfo",userInfo);
        map.put("deleteBy",deleteBy);
        this.sqlSession.update("%s.moveAllRolesOfPicsUser".formatted(getNamespace()),map);
    }
}