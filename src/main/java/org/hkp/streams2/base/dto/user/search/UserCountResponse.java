package org.hkp.streams2.base.dto.user.search;

import lombok.Data;

@Data
public class UserCountResponse {
    private int activeUserCount;
    private int activeManagerCount;
}
