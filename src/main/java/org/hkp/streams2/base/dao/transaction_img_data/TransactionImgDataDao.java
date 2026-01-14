package org.hkp.streams2.base.dao.transaction_img_data;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.model.TransactionImgData;
import org.springframework.stereotype.Component;

@Component
public class TransactionImgDataDao extends BaseDao<TransactionImgData> {
    public TransactionImgDataDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "TransactionImgDataNS";
    }
}