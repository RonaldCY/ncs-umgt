package org.hkp.streams2.base.dto.login;

import com.alibaba.fastjson2.JSONObject;
import lombok.Data;

@Data
public class GenerateDPTokenRequest extends JSONObject {
    private String ui;
}
