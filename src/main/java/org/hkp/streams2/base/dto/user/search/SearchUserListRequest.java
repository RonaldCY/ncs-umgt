package org.hkp.streams2.base.dto.user.search;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.hkp.streams2.base.criteria.Criteria;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchUserListRequest extends Criteria {

    private String staffName;

    private String email;

    private String fax;

    private String institutionId;

    private String orderBy;

    private String order;

    private Integer offset = 0;

    private Integer limit = 100;

    public Integer getLimit() {
        return limit > 100 ? 100 : limit;
    }

    public String getOrderBy() {
        if (StringUtils.isBlank(orderBy)) return null;
        return switch (orderBy) {
            case "staffName" -> "staff_name";
            case "staffEmail" -> "email";
            case "fax" -> "fax";
            case "staffPhoneNo" -> "phone_number";
            case "institutionId" -> "institution_id";
            default -> "";
        };
    }

}
