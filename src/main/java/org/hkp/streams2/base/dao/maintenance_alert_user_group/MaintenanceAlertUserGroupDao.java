package org.hkp.streams2.base.dao.maintenance_alert_user_group;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.model.MaintenanceAlertUserGroup;
import org.springframework.stereotype.Component;

@Component
public class MaintenanceAlertUserGroupDao extends BaseDao<MaintenanceAlertUserGroup> {
    public MaintenanceAlertUserGroupDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "MaintenanceAlertUserGroupNS";
    }
}