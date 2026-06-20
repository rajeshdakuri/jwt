package com.example.jwt.Securityconfig;

import com.example.jwt.Entity.UserTest;
import com.example.jwt.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class UserInfoDetailService implements UserDetailsService {

    @Autowired
    UserRepository userRepository;

    /**
     * gives user details to authentication provider.
     * @param username the username identifying the user whose data is required.
     * @return
     * @throws UsernameNotFoundException
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<UserTest> l = userRepository.findByName(username);
        if (l.isPresent()) {
            return new UserInfoDetails(l.get());
        }
        throw new UsernameNotFoundException("User not found");
    }
}
