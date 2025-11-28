package org.hkp.streams2.base.dao.maintenance_alert;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.model.MaintenanceAlert;
import org.springframework.stereotype.Component;

@Component
public class MaintenanceAlertDao extends BaseDao<MaintenanceAlert> {
    public MaintenanceAlertDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "MaintenanceAlertNS";
    }
}