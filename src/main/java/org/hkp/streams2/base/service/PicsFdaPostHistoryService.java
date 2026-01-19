package org.hkp.streams2.base.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dao.pics_post_history.PicsFdaPostHistoryDao;
import org.hkp.streams2.base.dto.pics_post_history.PicsFdaPostHistoryDisplay;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(rollbackFor = Exception.class)
public class PicsFdaPostHistoryService {

    private final Logger logger = LogManager.getLogger(PicsFdaPostHistoryService.class);

    @Autowired
    private PicsFdaPostHistoryDao picsFdaPostHistoryDao;

    public List<PicsFdaPostHistoryDisplay> findActivePostingByUi(String ui){
        return picsFdaPostHistoryDao.findActivePostingByUi(ui);
    }
    public List<PicsFdaPostHistoryDisplay> findActivePostingByAkPostList(List<String> akPost){
        return picsFdaPostHistoryDao.findActivePostingByAkPostList(akPost);
    }
    public List<PicsFdaPostHistoryDisplay> findActivePostingByUiAkPost(String akPost, String ui){
        return picsFdaPostHistoryDao.findActivePostingByUiAkPost(akPost, ui);
    }

}
