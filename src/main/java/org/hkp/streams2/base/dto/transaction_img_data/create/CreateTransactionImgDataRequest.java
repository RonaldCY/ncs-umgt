package org.hkp.streams2.base.dto.transaction_img_data.create;

import lombok.Data;

@Data
public class CreateTransactionImgDataRequest {
    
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