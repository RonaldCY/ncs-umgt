package org.hkp.streams2.base.util;

import lombok.val;
import org.apache.commons.collections.CollectionUtils;
import org.hkp.streams2.base.dao.BaseDao;
import org.hkp.streams2.base.exception.SystemException;
import org.hkp.streams2.base.model.Entity;

import java.util.List;

public class UpsertUtils {

    public static <T extends Entity, R extends BaseDao<T>> void batchUpsert(List<T> model, R dao, String recBy){
        batchUpsert(model, dao, recBy, null);
    }

    public static <T extends Entity, R extends BaseDao<T>> void batchUpsert(List<T> model, R dao, String recBy, Object parentKey){

        val toUpdateList = model.stream().filter(t -> t.getId() != null).toList();
        val excludeIdList = toUpdateList.stream().map(T::getId).toList();
        val toAddList = model.stream().filter(t -> t.getId() == null).toList();

        dao.batchDelete(parentKey, excludeIdList, recBy);

        toUpdateList.stream().forEach(t -> {
            try {
                dao.update(t, recBy);
            } catch (SystemException e) {
                throw new RuntimeException(e);
            }
        });

        if(CollectionUtils.isNotEmpty(toAddList)){
            dao.batchInsert(toAddList, recBy);
        }
    }
}
