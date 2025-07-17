package org.hkp.streams2.base.dto.user.search;

import lombok.Getter;
import lombok.AllArgsConstructor;

import java.util.List;

@Getter
@AllArgsConstructor
public class SearchUserResponse {
    private List<SearchUserDTO> searchUserDTOList;
    private Integer count;
}