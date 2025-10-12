package org.hkp.streams2.base.dto.role.search;

import lombok.Data;
import java.util.Date;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Data
public class SearchRoleDTO {
  
    private Long id;

    private String roleName;
  
    private String roleDesc;
  
    private String status;

    private String roleType;

    private String staffInd;

    private LocalDateTime createTime;
  
    private String createBy;
  
    private LocalDateTime updateTime;
  
    private String updateBy;
  
    private boolean deleted;
  
    private LocalDateTime deleteTime;
  
    private String deleteBy;
  
}