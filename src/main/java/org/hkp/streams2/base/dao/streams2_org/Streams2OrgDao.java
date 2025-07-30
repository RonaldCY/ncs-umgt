package org.hkp.streams2.base.dao.streams2_org;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.dto.LabelValueBean;
import org.hkp.streams2.base.model.Streams2Org;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class Streams2OrgDao extends BaseDao<Streams2Org> {
    public Streams2OrgDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "Streams2OrgNS";
    }

    public List<LabelValueBean> getIndustryCategoryMap() {
        return super.sqlSession.selectList("%s.getIndustryCategoryMap".formatted(getNamespace()));
    }
}