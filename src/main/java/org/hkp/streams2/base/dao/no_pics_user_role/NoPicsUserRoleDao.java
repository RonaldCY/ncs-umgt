package org.hkp.streams2.base.dao.no_pics_user_role;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.dto.internal_no_pics_user.create.CreateInternalNoPicsUserReq;
import org.hkp.streams2.base.dto.internal_pics_user.create.CreateUserProfileReq;
import org.hkp.streams2.base.dto.internal_pics_user.search.InternalUserInfo;
import org.hkp.streams2.base.model.InternalNoPicsUser;
import org.hkp.streams2.base.model.NoPicsUserRole;
import org.hkp.streams2.base.model.PicsUserRole;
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

    public void batchInsertNoPicsUserRoles(CreateInternalNoPicsUserReq request, String createBy){
        Map<String,Object> map= new HashMap<>();
        map.put("roleIdList",request.getRoleIdList());
        map.put("userInfo",request.getUserInfo());
        map.put("createBy",createBy);
        this.sqlSession.insert("%s.batchInsertNoPicsUserRoles".formatted(getNamespace()),map);
    }

    public List<Long> findNoPicsUserRoles(Long internalNoPicsUserId){
        return  this.sqlSession.selectList("%s.findNoPicsUserRoles".formatted(getNamespace()),internalNoPicsUserId);
    }

    public void delNoPicsUserRoles(List<Long> roleIdList,Long internalNoPicsUserId, String deleteBy, String deleteByType){
        Map<String,Object> map= new HashMap<>();
        map.put("roleIdList",roleIdList);
        map.put("internalNoPicsUserId",internalNoPicsUserId);
        map.put("deleteBy",deleteBy);
        map.put("deleteByType",deleteByType);
        this.sqlSession.update("%s.delNoPicsUserRoles".formatted(getNamespace()),map);
    }

    public List<Integer> getIdsByUserRoleInfo(List<Long> roleIdList,Long internalNoPicsUserId){
        Map<String,Object> map= new HashMap<>();
        map.put("roleIdList",roleIdList);
        map.put("internalNoPicsUserId",internalNoPicsUserId);
        return  this.sqlSession.selectList("%s.getIdsByUserRoleInfo".formatted(getNamespace()));
    }

    public void addNoPicsUserRoles(List<Long> roleIdList, Long internalNoPicsUserId, String createBy, String createByType){
        Map<String,Object> map= new HashMap<>();
        map.put("roleIdList",roleIdList);
        map.put("internalNoPicsUserId",internalNoPicsUserId);
        map.put("createBy",createBy);
        map.put("createByType",createByType);
        map.put("updateByType",createByType);
        this.sqlSession.insert("%s.addNoPicsUserRoles".formatted(getNamespace()),map);
    }

    public void moveAllRolesOfNoPicsUser(InternalNoPicsUser noPicsUser, String deleteBy,String deleteByType){
        Map<String,Object> map= new HashMap<>();
        map.put("noPicsUser",noPicsUser);
        map.put("deleteBy",deleteBy);
        map.put("deleteByType",deleteByType);
        this.sqlSession.update("%s.moveAllRolesOfNoPicsUser".formatted(getNamespace()),map);
    }

    public List<NoPicsUserRole> getNoPicsUserRolesByAkPost(List<Long> roleIdList, InternalNoPicsUser userInfo){
        Map<String,Object> map= new HashMap<>();
        map.put("roleIdList",roleIdList);
        map.put("userInfo",userInfo);
        return  this.sqlSession.selectList("%s.getNoPicsUserRolesByAkPost".formatted(getNamespace()),map);
    }


    public void updateNoPicsUserRoles(List<NoPicsUserRole> noPicsUserRoles,InternalNoPicsUser userInfo, String updateBy, String updateByType){
        Map<String,Object> map= new HashMap<>();
        map.put("noPicsUserRoles",noPicsUserRoles);
        map.put("userInfo",userInfo);
        map.put("updateBy",updateBy);
        map.put("updateByType",updateByType);
        this.sqlSession.update("%s.updateNoPicsUserRoles".formatted(getNamespace()),map);
    }

}