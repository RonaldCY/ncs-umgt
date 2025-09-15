package org.hkp.streams2.base.model;

import lombok.Data;

@Data
public class InternalPicsUser extends Entity {
    
    private String akPost;

    private String status;

    private String caseReference;

    private Integer securityLevel;

    private String createByType;

    private String updateByType;

    private String deleteByType;
}