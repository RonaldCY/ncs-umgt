package org.hkp.streams2.base.dao.pics_post_history;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.criteria.Criteria;
import org.hkp.streams2.base.criteria.CriteriaMap;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.dto.pics_post_history.PicsFdaPostHistoryDisplay;
import org.hkp.streams2.base.model.Entity;
import org.hkp.streams2.base.model.RoleFunction;
import org.springframework.stereotype.Component;

import java.util.List;

@Mapper
@Component
public class PicsFdaPostHistoryDao extends BaseDao<Entity> {
    public PicsFdaPostHistoryDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    public List<PicsFdaPostHistoryDisplay> findActivePostingByUi(String ui){
        return sqlSession.selectList("findActivePostingByUi", CriteriaMap.create().add("ui", ui).toMap());
    }
    public List<PicsFdaPostHistoryDisplay> findActivePostingByAkPostList(List<String> akPost){
        return sqlSession.selectList("findActivePostingByAkPostList", CriteriaMap.create().add("akPostList", akPost).toMap());
    }

    public List<PicsFdaPostHistoryDisplay> findActivePostingByUiAkPost(String akPost, String ui){
        return sqlSession.selectList("findActivePostingByUiAkPost", CriteriaMap.create().add("akPost", akPost).add("ui", ui).toMap());
    }

    @Override
    protected String getNamespace() {
        return "PicsFdaPostHistoryNS";
    }
}
