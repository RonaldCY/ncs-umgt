package org.hkp.streams2.base.audit;

import lombok.Getter;

@Getter
public enum AuditActionType {
    CREATE("CREATE"),
    UPDATE("UPDATE"),
    SEARCH("SEARCH"),
    QUERY("QUERY"),
    DELETE("DELETE"),
    EXPORT("EXPORT"),
    DOWNLOAD("DOWNLOAD"),
    IMPORT("IMPORT"),
    PRINT("PRINT"),
    ENTITY_CHANGE("ENTITY CHANGE"),
    COMBINE_ENTITY("COMBINE ENTITY");
    // login ...


    private String value;

    AuditActionType(String value){
        this.value = value;
    }

    public String getValue(){
        return this.value;
    }

}
