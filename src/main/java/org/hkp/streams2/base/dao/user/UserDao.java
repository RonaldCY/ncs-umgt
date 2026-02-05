package org.hkp.streams2.base.dao.user;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.criteria.Criteria;
import org.hkp.streams2.base.criteria.CriteriaMap;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.dto.internal_pics_user.InternalUserPrivilege;
import org.hkp.streams2.base.dto.user.search.ExternalUserPrivilege;
import org.hkp.streams2.base.dto.user.search.SearchUserListRequest;
import org.hkp.streams2.base.dto.user.search.UserCountResult;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.model.User;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Component
public class UserDao extends BaseDao<User> {
    public UserDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "UserNS";
    }

    public List<UserCountResult> getUserCountsForInternal(String request) {
        return super.sqlSession.selectList("%s.getUserCountsForInternal".formatted(getNamespace()), request);
    }

    public List<User> findUsers(SearchUserListRequest request) {
        return super.sqlSession.selectList("%s.findUsers".formatted(getNamespace()),request);
    }

    public int countSearchUser(SearchUserListRequest request) {
        return super.sqlSession.selectOne("%s.countSearchUser".formatted(getNamespace()),request);
    }

    public List<User> findExternalUsers(SearchUserListRequest request) {
        return super.sqlSession.selectList("%s.findExternalUsers".formatted(getNamespace()),request);
    }

    public int countSearchExternalUser(SearchUserListRequest request) {
        return super.sqlSession.selectOne("%s.countSearchExternalUser".formatted(getNamespace()),request);
    }


    public Long getUserMaxId() {
        return super.sqlSession.selectOne("%s.getUserMaxId".formatted(getNamespace()));
    }

    public User findUserByIdIgnoreCheckingDisableAndDelete(Long id) {
        return super.sqlSession.selectOne("%s.findUserByIdIgnoreCheckingDisableAndDelete".formatted(getNamespace()),id);
    }

    public User findUserByEmail(String email) {
        return super.sqlSession.selectOne("%s.findUserByEmail".formatted(getNamespace()),email);
    }

    public void deleteUser(User model, String deleteBy){
        model.setDeleteBy(deleteBy);
        this.sqlSession.update("%s.deleteUser".formatted(getNamespace()), model);
    }

    public void updateUser(User model, String updateBy) throws SystemException {
        model.setUpdateBy(updateBy);
        Integer result = this.sqlSession.update("%s.updateUser".formatted(getNamespace()), model);
        if (result == 0) {
            throw new SystemException("Data has been changed before you update, please refresh and try again", result);
        }
    }

    public User findActiveUserByEmail(String email){
        return sqlSession.selectOne("%s.findActiveUserByEmail".formatted(getNamespace()), email);
    }

    public User findActiveUserById(String userId){
        return sqlSession.selectOne("%s.findActiveUserById".formatted(getNamespace()), userId);
    }

    public LocalDateTime getCurrentTime(){
        return sqlSession.selectOne("%s.getCurrentTime".formatted(getNamespace()));
    }

    public void updateOtp(Long userId, String otp){
        Map params = CriteriaMap.create().add("userId", userId).add("otp", otp).toMap();
        sqlSession.update("%s.updateOtp".formatted(getNamespace()), params);
    }

    public void updateFailedLoginAttempts(Long userId, Boolean locked){
        sqlSession.update("%s.updateFailedLoginAttempts".formatted(getNamespace()), CriteriaMap.create().add("userId", userId).add("locked", locked).toMap());
    }

    public List<ExternalUserPrivilege> getUserPrivilegeByAccId(Long accId){
        return sqlSession.selectList("%s.getUserPrivilegeByAccId".formatted(getNamespace()), accId);
    }

    public User findByEmail(String email){
        return sqlSession.selectOne("%s.findByEmail".formatted(getNamespace()), email);
    }
    public void resetFailedLoginAttemptsTimes(String accId){
        sqlSession.update("%s.resetFailedLoginAttemptsTimes".formatted(getNamespace()), accId);
    }
    public User findUserByUserId(String accId){
        return sqlSession.selectOne("%s.findUserByUserId".formatted(getNamespace()), accId);
    }

}