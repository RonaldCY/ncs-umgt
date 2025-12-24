package org.hkp.streams2.base.util;

import org.hkp.streams2.base.dto.UserIdentityDTO;
import org.springframework.stereotype.Component;

/**
 * 容器， 持有用户信息，用于代替session对象
 */
@Component
public class HostHolder {

    // 线程隔离
    private ThreadLocal<UserIdentityDTO> posts = new ThreadLocal<>();

    public void setAccountProfile(UserIdentityDTO accountProfile){
        posts.set(accountProfile);
    }

    public UserIdentityDTO getAccountProfile(){
        return posts.get();
    }

    // 清除内存中的map，以防过多垃圾
    public void clear(){
        posts.remove();
    }

}
