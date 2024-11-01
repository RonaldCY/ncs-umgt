//package org.hkp.streams2.intf.dao;
package org.hkp.streams2.labelling.dao;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.labelling.criteria.CriteriaMap;
import org.hkp.streams2.labelling.exception.SystemAccessDeniedException;
import org.hkp.streams2.labelling.exception.SystemException;
import org.hkp.streams2.labelling.model.Entity;

import java.util.List;
import java.util.Map;

public abstract class BaseDao<T extends Entity> {

    protected abstract String getNamespace();

    protected final SqlSession sqlSession;

    public BaseDao(SqlSession sqlSession){
        this.sqlSession = sqlSession;
    }

    public T insert(T model, String createBy){
        model.setCreateBy(createBy);
        model.setUpdateBy(createBy);
        this.sqlSession.insert("%s.insert".formatted(getNamespace()), model);
        return model;
    }

    public void update(T model, String updateBy) throws SystemException {
        model.setUpdateBy(updateBy);
        Integer result = this.sqlSession.update("%s.update".formatted(getNamespace()), model);
        if (result == 0){
            throw new SystemException("Data has been changed before you update, please refresh and try again", result);
        }
    }

    public List<T> findByCriteria(Map criteria){
        return this.sqlSession.selectList("%s.findByCriteria".formatted(getNamespace()), criteria);
    }

    public Integer countByCriteria(Map criteria) {
        return this.sqlSession.selectOne("%s.countByCriteria".formatted(getNamespace()), criteria);
    }

    public List<T> findByCriteriaCheckUserRight(Map criteria, String findBy) throws SystemAccessDeniedException {
        criteria.put("findBy", findBy);
        if (!checkRightByCriteria(criteria)){
            throw new SystemAccessDeniedException("Access Denied: Contains one or more invalid elements");
        }

        return this.sqlSession.selectList("%s.findByCriteria".formatted(getNamespace()), criteria);
    }

    public List<T> countByCriteriaCheckUserRight(Map criteria, String findBy) throws SystemAccessDeniedException {
        criteria.put("findBy", findBy);
        if (!checkRightByCriteria(criteria)){
            throw new SystemAccessDeniedException("Access Denied: Contains one or more invalid elements");
        }

        return this.sqlSession.selectList("%s.findByCriteria".formatted(getNamespace()), criteria);
    }

    public Boolean checkRightByCriteria(Map criteria){
        return this.sqlSession.selectOne("%s.checkRightByCriteria".formatted(getNamespace()), criteria);
    }

    public void delete(T model, String deleteBy){
        model.setDeleteBy(deleteBy);
        this.sqlSession.update("%s.delete".formatted(getNamespace()), model);
    }

    public T findById(Long id){
        return this.sqlSession.selectOne("%s.findById".formatted(getNamespace()), id);
    }

    public T findByIdCheckUserRight(Long id, String findBy ) throws SystemAccessDeniedException {
        if (!this.checkRightByEntityId(id, findBy)){
            throw new SystemAccessDeniedException("Access Denied");
        }

        return this.sqlSession.selectOne("%s.findById".formatted(getNamespace()), id);
    }

    public Boolean checkRightByEntityId(Long entityId, String findBy){
        return this.sqlSession.selectOne("%s.checkRightById".formatted(getNamespace()), CriteriaMap.create().add("entityId", entityId).add("findBy", findBy).toMap());
    }

    public List<T> findAll() {
        return this.sqlSession.selectList("%s.findAll".formatted(getNamespace()));
    }

}
