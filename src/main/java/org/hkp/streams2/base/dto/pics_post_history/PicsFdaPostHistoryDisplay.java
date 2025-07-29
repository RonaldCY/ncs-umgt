package org.hkp.streams2.base.dto.pics_post_history;

import lombok.Data;

import java.sql.Date;

@Data
public class PicsFdaPostHistoryDisplay {
    private String postingDesc;
    private String cOfficerType;
    private String ui;
    private int akPost;
    private String cLocation;
    private String cPostType;
    private String designation;
    private String seqNo;
    private Date dateStart;
    private Date dateEnd;
    private String indActing;
}
