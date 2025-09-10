package org.hkp.streams2.base.dao.sys_mail_recipient;

import org.apache.ibatis.session.SqlSession;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.model.SysMailRecipient;
import org.springframework.stereotype.Component;

@Component
public class SysMailRecipientDao extends BaseDao<SysMailRecipient> {
    public SysMailRecipientDao(SqlSession sqlSession) {
        super(sqlSession);
    }

    @Override
    protected String getNamespace() {
        return "SysMailRecipientNS";
    }
}