package org.hkp.streams2.base.constant;

public enum MailTypeEnum {
    SMTP("SMTP"), GCIS("GCIS");

    private final String value;

    public String getValue(){
        return value;
    }

    MailTypeEnum(String value){
        this.value = value;
    }
}
