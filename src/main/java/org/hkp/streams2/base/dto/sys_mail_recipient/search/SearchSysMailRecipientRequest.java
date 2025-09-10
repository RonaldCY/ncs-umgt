package org.hkp.streams2.base.dto.sys_mail_recipient.search;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.AccessLevel;
import java.time.LocalDateTime;
import org.hkp.streams2.base.util.DateTimeUtil;
import org.hkp.streams2.base.criteria.Criteria;

import java.util.Map;
import java.util.Date;
import java.math.BigDecimal;

@Data
public class SearchSysMailRecipientRequest extends Criteria {
    
    private Long id;
    
    private Long sysMailId;
    
    private String type;
    
    private String emailAddr;
    
}