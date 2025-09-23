package org.hkp.streams2.base.model;

import lombok.Data;

@Data
public class PicsUserRole extends Entity {
    
    private Long internalPicsUserId;
    
    private Long roleId;

    private String createByType;

    private String updateByType;

    private String deleteByType;
}