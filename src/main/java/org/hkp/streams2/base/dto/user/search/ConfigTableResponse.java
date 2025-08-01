package org.hkp.streams2.base.dto.user.search;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConfigTableResponse {
    private String configKey;
    private String configType;
}
