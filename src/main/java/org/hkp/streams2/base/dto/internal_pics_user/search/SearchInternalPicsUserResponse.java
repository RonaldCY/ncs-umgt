package org.hkp.streams2.base.dto.internal_pics_user.search;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class SearchInternalPicsUserResponse {
    private List<SearchInternalPicsUserDTO> searchInternalPicsUserDTOList;
    private Integer count;
}