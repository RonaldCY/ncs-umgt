package org.hkp.streams2.base.criteria;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Map;

public class Criteria {
    public Map<Object, Object> toMap(){
        return new ObjectMapper().convertValue(this, new TypeReference<Map<Object, Object>>(){});
    }
}
