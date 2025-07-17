package org.hkp.streams2.base.dao.master_data;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.dto.LabelValueBean;
import org.hkp.streams2.base.model.MasterData;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MasterDataDao extends BaseDao<MasterData> {
    public MasterDataDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "MasterDataNS";
    }

    public MasterData selectMasterDataByCode(String code) {
        return super.sqlSession.selectOne("%s.selectMasterDataByCode".formatted(getNamespace()),code);
    }

    public List<MasterData> getCorporateListByCorpId(String type) {
        return super.sqlSession.selectList("%s.getCorporateListByCorpId".formatted(getNamespace()),type);
    }

    public List<LabelValueBean> getBankMap() {
        return super.sqlSession.selectList("%s.getBankMap".formatted(getNamespace()));
    }
}