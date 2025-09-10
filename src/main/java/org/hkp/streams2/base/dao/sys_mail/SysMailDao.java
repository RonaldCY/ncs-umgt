package org.hkp.streams2.base.dao.sys_mail;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.model.SysMail;
import org.springframework.stereotype.Component;

@Component
public class SysMailDao extends BaseDao<SysMail> {
    public SysMailDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "SysMailNS";
    }
}