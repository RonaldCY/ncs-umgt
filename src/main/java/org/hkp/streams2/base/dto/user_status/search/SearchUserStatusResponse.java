package org.hkp.streams2.base.dto.user_status.search;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class SearchUserStatusResponse {
    private List<SearchUserStatusDTO> searchUserStatusDTOList;
    private Integer count;
}