package org.hkp.streams2.base.service;

import org.hkp.streams2.base.dao.pics_fda_posting.PicsFdaPostingDao;
import org.hkp.streams2.base.dto.internal_pics_user.Posting;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(rollbackFor = Exception.class)
public class PicsFdaPostingService {

    @Autowired
    private PicsFdaPostingDao picsFdaPostingDao;

    public Posting getPostingByAkPost(Long akPost){
        return picsFdaPostingDao.getPostingByAkPost(akPost);
    }
}
