package org.hkp.streams2.base.dto.streams2_org.search;

import lombok.Data;
import org.apache.commons.lang3.StringUtils;
import org.hkp.streams2.base.criteria.Criteria;

@Data
public class SearchStreamsOrgRequest extends Criteria {
    private String institutionStr;
    private String name;

    private String industryCategory;

    private String status;

    private Integer limit;

    private Integer offset;

    private String orderBy;

    private String order;

    public String getOrderBy() {
        if (StringUtils.isBlank(orderBy)) return null;
        return switch (orderBy) {
            case "industryCategory" -> "industry_category";
            case "name" -> "name";
            case "institutionStr" -> "institution_str";
            case "status" -> "status";
            default -> "";
        };
    }
}
