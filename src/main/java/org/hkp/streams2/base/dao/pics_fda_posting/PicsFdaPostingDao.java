package org.hkp.streams2.base.dao.pics_fda_posting;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.dto.internal_pics_user.Posting;
import org.hkp.streams2.base.model.Entity;
import org.springframework.stereotype.Component;

@Mapper
@Component
public class PicsFdaPostingDao extends BaseDao<Entity> {

    @Override
    protected String getNamespace() {
        return "PicsFdaPostingNS";
    }

    public PicsFdaPostingDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    public Posting getPostingByAkPost(Long akPost){
        return sqlSession.selectOne("getPostingByAkPost".formatted(getNamespace()), akPost);
    }
}
