package org.hkp.streams2.base.dao.streams2_org;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.dto.LabelValueBean;
import org.hkp.streams2.base.dto.streams2_org.search.SearchStreamsOrgRequest;
import org.hkp.streams2.base.model.Streams2Org;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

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


    public List<Streams2Org> searchStreamsOrg(SearchStreamsOrgRequest criteria){
        return this.sqlSession.selectList("%s.searchStreamsOrg".formatted(getNamespace()), criteria);
    }

    public Integer countSearchStreamsOrg(SearchStreamsOrgRequest criteria) {
        return this.sqlSession.selectOne("%s.countSearchStreamsOrg".formatted(getNamespace()), criteria);
    }

    public boolean checkDuplicateUserOrganisation(Long id,String name, String industryCategory) {
        Map<String, Object> request = new HashMap<>();
        request.put("id", id);
        request.put("name", name);
        request.put("industryCategory", industryCategory);
        return this.sqlSession.selectOne("%s.checkDuplicateUserOrganisation".formatted(getNamespace()), request);
    }

    public Streams2Org findStreamsOrgByInstitutionId(Long institutionId) {
        return this.sqlSession.selectOne("%s.findStreamsOrgByInstitutionId".formatted(getNamespace()), institutionId);
    }
}