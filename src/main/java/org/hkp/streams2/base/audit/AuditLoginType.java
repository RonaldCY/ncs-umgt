package org.hkp.streams2.base.audit;

public enum AuditLoginType {
    PICS("P"), NON_PICS("N"), EXTERNAL("E");

    private String value;

    AuditLoginType(String value){
        this.value = value;
    }

    public String getValue(){
        return this.value;
    }

    public static AuditLoginType fromValue(String value) {
        for (AuditLoginType type : values()) {
            if (type.value.equalsIgnoreCase(value)) {
                return type;
            }
        }
        return null; // 或抛异常
    }
}
