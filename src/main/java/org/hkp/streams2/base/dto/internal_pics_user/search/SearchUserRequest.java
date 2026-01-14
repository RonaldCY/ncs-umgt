package org.hkp.streams2.base.dto.internal_pics_user.search;

import lombok.Data;
import org.hkp.streams2.base.criteria.Criteria;

/**
 * @author P1344351
 * @date 2025/5/13
 */
@Data
public class SearchUserRequest extends Criteria {
    private SrchFieldsForUser searchFields;
    private Integer limit;
    private Integer offset;
    private String orderBy;
    private String order;
}
