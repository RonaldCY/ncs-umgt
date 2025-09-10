package org.hkp.streams2.base.dto.sys_mail;

import lombok.Data;
import org.hkp.streams2.base.constant.MailTypeEnum;

import java.util.Arrays;
import java.util.List;

@Data
public class SysMailParam {
    private String subject;
    private String content;
    private List<String> to;
    private List<String> cc;
    private List<String> bcc;

    private MailTypeEnum mailType;

    public SysMailParam(String subject, String content, MailTypeEnum mailType, String... to){
        this.subject = subject;
        this.content = content;
        this.mailType = mailType;
        this.to = Arrays.asList(to);
    }
}
