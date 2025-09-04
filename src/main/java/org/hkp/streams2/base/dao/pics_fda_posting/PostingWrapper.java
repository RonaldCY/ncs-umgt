package org.hkp.streams2.base.dao.pics_fda_posting;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.hkp.streams2.base.dto.pics_post_history.PicsFdaPostHistoryDisplay;
import org.hkp.streams2.base.model.InternalNoPicsUser;

import java.util.List;

@Data
@AllArgsConstructor
public class PostingWrapper {
    private String loginType;
    private List<PicsFdaPostHistoryDisplay> postingList;
    private InternalNoPicsUser internalNoPicsUser;

}
