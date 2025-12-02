package org.hkp.streams2.base.dao.maintenance_alert;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.dto.internal_no_pics_user.update.InternalNoPicsUserPrivilege;
import org.hkp.streams2.base.model.MaintenanceAlert;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class MaintenanceAlertDao extends BaseDao<MaintenanceAlert> {
    public MaintenanceAlertDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "MaintenanceAlertNS";
    }

    public List<Map<String,String>> getMaintenanceAlertList(String userType) {
        return sqlSession.selectList("%s.getMaintenanceAlertList".formatted(getNamespace()), userType);
    }
}