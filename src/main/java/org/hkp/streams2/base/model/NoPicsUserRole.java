package org.hkp.streams2.base.model;

import lombok.Data;

@Data
public class NoPicsUserRole extends Entity {
    
    private Long roleId;
    
    private Long internalNoPicsUserId;

    private String createByType;

    private String updateByType;

    private String deleteByType;
}