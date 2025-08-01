package org.hkp.streams2.base.dto.internal_no_pics_user.search;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class SearchInternalNoPicsUserResponse {
    private List<SearchInternalNoPicsUserDTO> searchInternalNoPicsUserDTOList;
    private Integer count;
}