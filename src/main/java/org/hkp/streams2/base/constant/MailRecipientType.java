package org.hkp.streams2.base.constant;

public enum MailRecipientType {
    TO("TO"), CC("CC"), BCC("BCC");

    private final String value;

    public String getValue(){
        return value;
    }

    MailRecipientType(String value){
        this.value = value;
    }
}
