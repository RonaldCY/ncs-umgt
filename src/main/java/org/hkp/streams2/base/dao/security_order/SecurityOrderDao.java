package org.hkp.streams2.base.dao.security_order;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.dto.security_order.search.SearchSecurityOrderDTO;
import org.hkp.streams2.base.model.SecurityOrder;
import org.springframework.stereotype.Component;

@Component
public class SecurityOrderDao extends BaseDao<SecurityOrder> {
    public SecurityOrderDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "SecurityOrderNS";
    }

    public SearchSecurityOrderDTO getLandingInfo() {
        return this.sqlSession.selectOne(getNamespace() + ".getLandingInfo");
    }
}