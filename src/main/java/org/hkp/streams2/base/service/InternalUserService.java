package org.hkp.streams2.base.service;

import org.hkp.streams2.base.audit.AuditLoginType;
import org.hkp.streams2.base.audit.AuditTrailApi;
import org.hkp.streams2.base.dao.internal_no_pics_user.InternalNoPicsUserDao;
import org.hkp.streams2.base.dao.pics_fda_posting.InternalUserDao;
import org.hkp.streams2.base.dto.internal_no_pics_user.update.InternalNoPicsUserPrivilege;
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
    @Autowired
    private AuditTrailApi auditTrailApi;
    public Map<String, PrivilegeItem> findUserPrivilegesByAkPost(Long akPost){
        Map<String, PrivilegeItem> privilegesMap = new HashMap<>();

        List<InternalUserPrivilege> userPrivilegeList = internalUserDao.getUserPrivilegeByAkPost(akPost);

        for (InternalUserPrivilege privilege: userPrivilegeList) {
            String functionCode = privilege.getFunctionCode();

            PrivilegeItem privilegeItem = privilegesMap.getOrDefault(functionCode, new PrivilegeItem());

            privilegeItem.setCanView(privilegeItem.isCanView() || privilege.isCanView());
            privilegeItem.setCanCreate(privilegeItem.isCanCreate() || privilege.isCanCreate());
            privilegeItem.setCanEdit(privilegeItem.isCanEdit() || privilege.isCanEdit());
            privilegeItem.setCanDelete(privilegeItem.isCanDelete() || privilege.isCanDelete());

            privilegesMap.put(privilege.getFunctionCode(), privilegeItem);
        }
        return privilegesMap;
    }

    public Map<String, PrivilegeItem> findNoPicsUserPrivilegesByUi(String ui){
        Map<String, PrivilegeItem> privilegesMap = new HashMap<>();

        List<InternalNoPicsUserPrivilege> userPrivilegeList = internalNoPicsUserDao.getNoPicsUserPrivilegeByUi(ui);

        for (InternalNoPicsUserPrivilege privilege: userPrivilegeList) {
            String functionCode = privilege.getFunctionCode();

            PrivilegeItem privilegeItem = privilegesMap.getOrDefault(functionCode, new PrivilegeItem());

            privilegeItem.setCanView(privilegeItem.isCanView() || privilege.isCanView());
            privilegeItem.setCanCreate(privilegeItem.isCanCreate() || privilege.isCanCreate());
            privilegeItem.setCanEdit(privilegeItem.isCanEdit() || privilege.isCanEdit());
            privilegeItem.setCanDelete(privilegeItem.isCanDelete() || privilege.isCanDelete());

            privilegesMap.put(privilege.getFunctionCode(), privilegeItem);
        }
        return privilegesMap;
    }

    public InternalNoPicsUser getInternalNoPicsUserByUi(String ui){
        return internalNoPicsUserDao.findByUi(ui);
    }

    public void updateCaseReferenceByNonPicsUserId(Long internalNoPicsUserId, String caseRef,String loginType){
        InternalNoPicsUser internalNoPicsUser = internalNoPicsUserDao.findNoPicsUserById(internalNoPicsUserId);

        internalNoPicsUserDao.updateCaseReferenceByNonPicsUserId(internalNoPicsUserId, caseRef,loginType);

        auditTrailApi.dataLog(
                AuditTrailApi.AuditContext.dataLogBuilder(
                        AuditLoginType.NON_PICS,
                        String.valueOf(internalNoPicsUserId),
                        caseRef,
                        "Login",
                        "Login",
                        "User Login successfully",
                        internalNoPicsUser,
                        internalNoPicsUserDao.findNoPicsUserById(internalNoPicsUserId)
                ).build()
        );
    }

    public LocalDateTime getCurrentTime(){
        return internalNoPicsUserDao.getCurrentTime();
    }
}
