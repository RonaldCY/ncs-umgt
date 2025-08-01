package org.hkp.streams2.base.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchListResult<T> {

   private List<T> searchListData;

   private Integer total;
}
