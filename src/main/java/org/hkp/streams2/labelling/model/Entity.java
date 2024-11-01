package org.hkp.streams2.labelling.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Entity {
    private Long id;
    private LocalDateTime createTime;
    private String createBy;
    private LocalDateTime updateTime;
    private String updateBy;
    private Boolean deleted;
    private LocalDateTime deleteTime;
    private String deleteBy;
}