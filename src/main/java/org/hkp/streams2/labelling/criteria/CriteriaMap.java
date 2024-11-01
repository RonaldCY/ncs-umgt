package org.hkp.streams2.labelling.criteria;

import java.util.HashMap;
import java.util.Map;

public class CriteriaMap {

    private Map map;
    private CriteriaMap(){
        map = new HashMap();
    }

    public static CriteriaMap create(){
        return new CriteriaMap();
    }

    public CriteriaMap add(Object key, Object value){
        map.put(key, value);
        return this;
    }

    public Map toMap(){
        return map;
    }
}
