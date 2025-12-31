package org.hkp.streams2.base.dto.login;

import com.alibaba.fastjson2.JSONObject;
import lombok.Data;

import java.util.List;

@Data
public class GenerateDPTokenRequest extends JSONObject {
    private String ui;
    private List<String> postCodeList;
}
