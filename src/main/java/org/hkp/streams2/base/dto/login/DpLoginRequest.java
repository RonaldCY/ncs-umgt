package org.hkp.streams2.base.dto.login;

import com.alibaba.fastjson2.JSONObject;
import lombok.Data;

@Data
public class DpLoginRequest {
    private String akPost;
    private String caseRef;
}
