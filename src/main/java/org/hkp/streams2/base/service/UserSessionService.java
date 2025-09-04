package org.hkp.streams2.base.service;

import lombok.val;
import org.apache.commons.lang3.StringUtils;
import org.hkp.streams2.base.exception.SystemException;
import org.infinispan.client.hotrod.RemoteCacheManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(rollbackFor = Exception.class)
public class UserSessionService {

    @Autowired
    private RemoteCacheManager remoteCacheManager;

    public String getCaptchaWord(String sessionId) throws SystemException{
        val remoteCache = remoteCacheManager.getCache("user-session");

        val captchaWord = remoteCache.get(sessionId);

        if(captchaWord == null){
            throw new SystemException("Session is invalid");
        }

        return (String) captchaWord;
    }
}
