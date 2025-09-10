package org.hkp.streams2.base.service;

import org.hkp.streams2.base.dao.internal_no_pics_user.InternalNoPicsUserDao;
import org.hkp.streams2.base.dao.pics_fda_posting.InternalUserDao;
import org.hkp.streams2.base.dto.internal_pics_user.InternalUserPrivilege;
import org.hkp.streams2.base.dao.pics_fda_posting.PicsFdaPostingDao;
import org.hkp.streams2.base.dto.internal_pics_user.PrivilegeItem;
import org.hkp.streams2.base.model.InternalNoPicsUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional(rollbackFor = Exception.class)
public class InternalUserService {

    @Autowired
    private PicsFdaPostingDao picsFdaPostingDao;

    @Autowired
    private InternalUserDao internalUserDao;

    @Autowired
    private InternalNoPicsUserDao internalNoPicsUserDao;

    public Map<String, PrivilegeItem> findUserPrivilegesByAkPost(Long akPost){
        Map<String, PrivilegeItem> privilegesMap = new HashMap<>();

        List<InternalUserPrivilege> userPrivilegeList = internalUserDao.getUserPrivilegeByAkPost(akPost);

        for (InternalUserPrivilege privilege: userPrivilegeList) {
            PrivilegeItem privilegeItem = new PrivilegeItem();
            privilegeItem.setCanCreate(privilege.isCanCreate());
            privilegeItem.setCanDelete(privilege.isCanCreate());
            privilegeItem.setCanView(privilege.isCanView());
            privilegeItem.setCanEdit(privilege.isCanEdit());

            privilegesMap.put(privilege.getFunctionCode(), privilegeItem);
        }
        return privilegesMap;
    }

    public InternalNoPicsUser getInternalNoPicsUserByUi(String ui){
        return internalNoPicsUserDao.findByUi(ui);
    }

    public void updateCaseReferenceByNonPicsUserId(Long internalNoPicsUserId, String caseRef){
        internalNoPicsUserDao.updateCaseReferenceByNonPicsUserId(internalNoPicsUserId, caseRef);
    }

    public LocalDateTime getCurrentTime(){
        return internalNoPicsUserDao.getCurrentTime();
    }
}
