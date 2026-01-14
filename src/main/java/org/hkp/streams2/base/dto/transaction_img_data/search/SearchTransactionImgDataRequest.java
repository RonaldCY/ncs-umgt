package org.hkp.streams2.base.dto.transaction_img_data.search;

import lombok.Data;
import org.hkp.streams2.base.criteria.Criteria;

@Data
public class SearchTransactionImgDataRequest extends Criteria {
    
    private Long id;
    
    private String dataId;
    
    private String transactionId;
    
    private Integer headerId;
    
    private String dataBefore;
    
    private String dataAfter;
    
    private String createTimeOld;
    
    private String createByOld;
    
    private String updateTimeOld;
    
    private String updateByOld;
    
}