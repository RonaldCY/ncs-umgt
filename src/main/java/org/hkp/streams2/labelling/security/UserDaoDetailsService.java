package org.hkp.streams2.labelling.security;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class UserDaoDetailsService implements UserDetailsService {

    private final Logger logger = LoggerFactory.getLogger(UserDaoDetailsService.class);

//    @Autowired
//    UserMapper userMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

//        logger.debug("loadUserByUsername : %s".formatted(username));

//        val user = userMapper.findUserByName(username);

//        if(user == null){
//            throw new UsernameNotFoundException("User not found with username: " + username);
//        }

        return new User("user.getUserName()", "user.getPassword()", new ArrayList<>());
    }
}
