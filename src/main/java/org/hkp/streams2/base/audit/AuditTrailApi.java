package org.hkp.streams2.base.audit;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hkp.streams2.base.dao.transaction_img_data.TransactionImgDataDao;
import org.hkp.streams2.base.dao.transaction_log.TransactionLogDao;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.model.TransactionImgData;
import org.hkp.streams2.base.model.TransactionLog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.EnumMap;

import static org.hkp.streams2.base.util.JsonUtil.toJson;

@Component
public class AuditTrailApi {

    private final Logger logger = LogManager.getLogger(AuditTrailApi.class);

    @Autowired
    private TransactionLogDao transactionLogDao;

    @Autowired
    private TransactionImgDataDao transactionImageDataDao;


    // --------------------------------- Public API ---------------------------------

    /**
     * 简单日志
     */
    public Long simpleLog(AuditContext ctx, String... recordIds) {
        String recordIdsString = joinRecordIds(recordIds);
        return saveLog(ctx, recordIdsString, "N");
    }

    /**
     * 镜像日志 (Before/After)
     */
    public Long dataLog(AuditContext ctx, String... recordIds) {
        String recordIdsString = joinRecordIds(recordIds);
        Long tranId = saveLog(ctx, recordIdsString, "I");
        handleImageData(tranId, ctx.accId, ctx.beforeObj, ctx.afterObj);
        return tranId;
    }

    private Long saveLog(AuditContext ctx, String recordIds, String atFlag) {
        TransactionLog log = new TransactionLog();
        log.setAtFlag(atFlag);
        log.setActionByType(ctx.loginType);
        log.setActionBy(ctx.accId);
        log.setFunctionId(ctx.functionName);
        log.setAction(ctx.action);
        log.setRecordId(recordIds);
        log.setTableHitted(ctx.tableName);
        log.setDescription(ctx.description);
        //load caseRef from db
        String caseRef = ctx.caseRef;
        if (AuditLoginType.PICS.getValue().equals(ctx.loginType)){
            caseRef = transactionLogDao.loadCaseRefForInternalPics(ctx.accId);
        } else if (AuditLoginType.NON_PICS.getValue().equals(ctx.loginType)) {
            caseRef = transactionLogDao.loadCaseRefForInternalNonPics(ctx.accId);
        }
        log.setCaseRef(caseRef);

        transactionLogDao.insert(log, ctx.accId);
        return log.getId();
    }


    private Long saveLog(EntityChangeLogAuditContext ctx, String recordIds, String atFlag) {
        TransactionLog log = new TransactionLog();
        log.setAtFlag(atFlag);
        log.setActionBy(ctx.accId);
        log.setFunctionId(ctx.functionName);
        log.setAction(ctx.action);
        log.setRecordId(recordIds);
        log.setTableHitted(ctx.tableName);
        log.setDescription(ctx.description);
        log.setCaseRef(ctx.caseRef);

        transactionLogDao.insert(log, ctx.accId);
        return log.getId();
    }

    private void handleImageData(Long tranId, String accId, Object before, Object after) {
        try {
            TransactionImgData img = new TransactionImgData();
            img.setTransactionId(String.valueOf(tranId));
            img.setDataBefore(before != null ? toJson(before) : "{}");
            img.setDataAfter(after != null ? toJson(after) : "{}");
            transactionImageDataDao.insert(img, accId);
        } catch (Exception e) {
            logger.error("Failed to save image data for tranId: {}", tranId, e);
        }
    }

    private String joinRecordIds(String... ids) {
        if (ids == null || ids.length == 0) return "";
        // 使用 Java 8 String.join 简化代码
        return String.join(",", ids);
    }

    // --------------------------------- Parameter DTO ---------------------------------

    /**
     * 参数对象：解决参数列表过长的问题
     * 使用静态内部类 + Lombok (如果你有) 或者手写 Builder
     */
    public static class AuditContext {
        private String loginType;
        private String accId;
        private String caseRef;
        private String functionName;
        private String action;
        private String description;
        private String tableName;
        private Object beforeObj;
        private Object afterObj;
        private String entNumber;
        private String delEntNumber;
        private String cmbEntNumber;

        public AuditContext(AuditContextBuilder builder){
            this.loginType = builder.loginType;
            this.action = builder.action;
            this.caseRef = builder.caseRef;
            this.description = builder.description;
            this.functionName = builder.functionName;
            this.tableName = builder.tableName;
            this.accId = builder.accId;
            this.beforeObj = builder.beforeObj;
            this.afterObj = builder.afterObj;
            this.entNumber = builder.entNumber;
            this.delEntNumber = builder.delEntNumber;
            this.cmbEntNumber = builder.cmbEntNumber;
        }

        public String getDelEntNumber() {
            return delEntNumber;
        }

        public String getCmbEntNumber() {
            return cmbEntNumber;
        }

        public String getEntNumber() {
            return entNumber;
        }

        public Object getBeforeObj() {
            return beforeObj;
        }

        public Object getAfterObj() {
            return afterObj;
        }

        public String getLoginType() {
            return loginType;
        }

        public String getAccId() {
            return accId;
        }

        public String getCaseRef() {
            return caseRef;
        }

        public String getFunctionName() {
            return functionName;
        }

        public String getAction() {
            return action;
        }

        public String getDescription() {
            return description;
        }

        public String getTableName() {
            return tableName;
        }


        public static class EntityChangeLogAuditContextBuilder{

            private String loginType;
            private String accId;
            private String caseRef;
            private String functionName;
            private String action;
            private String description;
            private String tableName;
            private String entNumber;
            public EntityChangeLogAuditContextBuilder(AuditLoginType loginType, String accId, String caseRef, String functionName, String action, String description, String entNumber) {
                this.loginType = loginType.getValue();
                this.accId = accId;
                this.caseRef = caseRef;
                this.functionName = functionName;
                this.action = action;
                this.description = description;
                this.entNumber = entNumber;
            }

            public EntityChangeLogAuditContext build(){
                return new EntityChangeLogAuditContext(this);
            }

            public String getLoginType() {
                return loginType;
            }

            public String getAccId() {
                return accId;
            }

            public String getCaseRef() {
                return caseRef;
            }

            public String getFunctionName() {
                return functionName;
            }

            public String getAction() {
                return action;
            }

            public String getDescription() {
                return description;
            }

            public String getTableName() {
                return tableName;
            }

            public String getEntNumber() {
                return entNumber;
            }

        }

        public static class CombineEntityAuditContextBuilder{

            private String loginType;
            private String accId;
            private String caseRef;
            private String functionName;
            private String action;
            private String description;
            private String tableName;
            private Object beforeObj;
            private Object afterObj;
            private String entNumber;
            private String delEntNumber;
            private String cmbEntNumber;

            public CombineEntityAuditContextBuilder(AuditLoginType loginType, String accId, String caseRef, String functionName, String action, String description, Object beforeObj, Object afterObj) {
                this.loginType = loginType.getValue();
                this.accId = accId;
                this.caseRef = caseRef;
                this.functionName = functionName;
                this.action = action;
                this.description = description;
                this.delEntNumber = (String) beforeObj;
                this.cmbEntNumber = (String) afterObj;
            }
            public String getLoginType() {
                return loginType;
            }

            public String getAccId() {
                return accId;
            }

            public String getCaseRef() {
                return caseRef;
            }

            public String getFunctionName() {
                return functionName;
            }

            public String getAction() {
                return action;
            }

            public String getDescription() {
                return description;
            }

            public String getTableName() {
                return tableName;
            }

            public Object getBeforeObj() {
                return beforeObj;
            }

            public Object getAfterObj() {
                return afterObj;
            }

            public String getEntNumber() {
                return entNumber;
            }

            public String getDelEntNumber() {
                return delEntNumber;
            }

            public String getCmbEntNumber() {
                return cmbEntNumber;
            }
        }

        public static class AuditContextBuilder{

            private String loginType;
            private String accId;
            private String caseRef;
            private String functionName;
            private String action;
            private String description;
            private String tableName;
            private Object beforeObj;
            private Object afterObj;
            private String entNumber;
            private String delEntNumber;
            private String cmbEntNumber;

            public AuditContextBuilder(
                    AuditLoginType loginType,
                    String accId,
                    String caseRef,
                    String functionName,
                    String action,
                    String description
            ){
                this.loginType = loginType.getValue();
                this.accId = accId;
                this.caseRef = caseRef;
                this.functionName = functionName;
                this.action = action;
                this.description = description;
            }

            public AuditContextBuilder(
                    AuditLoginType loginType,
                    String accId,
                    String caseRef,
                    String functionName,
                    String action,
                    String description,
                    Object beforeObj,
                    Object afterObj
            ){
                this.loginType = loginType.getValue();
                this.accId = accId;
                this.caseRef = caseRef;
                this.functionName = functionName;
                this.action = action;
                this.description = description;
                this.beforeObj = beforeObj;
                this.afterObj = afterObj;
            }

            public AuditContextBuilder tableName(String tableName){
                this.tableName = tableName;
                return this;
            }

            public AuditContext build(){
                return new AuditContext(this);
            }

            public String getLoginType() {
                return loginType;
            }

            public String getAccId() {
                return accId;
            }

            public String getCaseRef() {
                return caseRef;
            }

            public String getFunctionName() {
                return functionName;
            }

            public String getAction() {
                return action;
            }

            public String getDescription() {
                return description;
            }

            public String getTableName() {
                return tableName;
            }

            public String getEntNumber() {
                return entNumber;
            }

            public String getDelEntNumber() {
                return delEntNumber;
            }

            public String getCmbEntNumber() {
                return cmbEntNumber;
            }
        }

        public static AuditContextBuilder simpleLogBuilder(
                AuditLoginType loginType,
                String accId,
                String caseRef,
                String functionName,
                String action,
                String description
        ){
            return new AuditContextBuilder(
                    loginType,
                    accId,
                    caseRef,
                    functionName,
                    action,
                    description
            );
        }

        public static AuditContextBuilder dataLogBuilder(
                AuditLoginType loginType,
                String accId,
                String caseRef,
                String functionName,
                String action,
                String description,
                Object beforeObj,
                Object afterObj
        ){
            return new AuditContextBuilder(
                    loginType,
                    accId,
                    caseRef,
                    functionName,
                    action,
                    description,
                    beforeObj,
                    afterObj
            );
        }

        public static AuditContext.EntityChangeLogAuditContextBuilder entityChangeLogBuilder(
                AuditLoginType loginType,
                String accId,
                String caseRef,
                String functionName,
                String action,
                String description,
                String entNumber
        ){
            return new AuditContext.EntityChangeLogAuditContextBuilder(
                    loginType,
                    accId,
                    caseRef,
                    functionName,
                    action,
                    description,
                    entNumber
            );
        }

        public static AuditContext.CombineEntityAuditContextBuilder combineEntityLogBuilder(
                AuditLoginType loginType,
                String accId,
                String caseRef,
                String functionName,
                String action,
                String description,
                String delEntNumber,
                String cmbEntNumber
        ){
            return new AuditContext.CombineEntityAuditContextBuilder(
                    loginType,
                    accId,
                    caseRef,
                    functionName,
                    action,
                    description,
                    delEntNumber,
                    cmbEntNumber
            );
        }
    }

    public static class EntityChangeLogAuditContext {

        private String loginType;
        private String accId;
        private String caseRef;
        private String functionName;
        private String action;
        private String description;
        private String tableName;
        private String entNumber;

        public EntityChangeLogAuditContext(AuditContext.EntityChangeLogAuditContextBuilder builder) {
            this.loginType = builder.getLoginType();
            this.action = builder.getAction();
            this.caseRef = builder.getCaseRef();
            this.description = builder.getDescription();
            this.functionName = builder.getFunctionName();
            this.tableName = builder.getTableName();
            this.accId = builder.getAccId();
            this.entNumber = builder.getEntNumber();
        }

        public String getLoginType() {
            return loginType;
        }

        public String getAccId() {
            return accId;
        }

        public String getCaseRef() {
            return caseRef;
        }

        public String getFunctionName() {
            return functionName;
        }

        public String getAction() {
            return action;
        }

        public String getDescription() {
            return description;
        }

        public String getTableName() {
            return tableName;
        }

        public String getEntNumber() {
            return entNumber;
        }
    }
}
