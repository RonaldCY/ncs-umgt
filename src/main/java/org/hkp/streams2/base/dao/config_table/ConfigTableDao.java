package org.hkp.streams2.base.dao.config_table;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.model.ConfigTable;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class ConfigTableDao extends BaseDao<ConfigTable> {
    public ConfigTableDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "ConfigTableNS";
    }


    public ConfigTable selectConfigTableDataByKeyAndType(Map<String,String> id) {
        return super.sqlSession.selectOne("%s.selectConfigTableDataByKeyAndType".formatted(getNamespace()),id);
    }

}