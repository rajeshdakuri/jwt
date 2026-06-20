package com.example.jwt.Securityconfig;

import com.example.jwt.Entity.UserTest;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;


public class UserInfoDetails implements UserDetails {

    private String username;
    private  String password;
    private   List<GrantedAuthority> authorities;

    public UserInfoDetails(UserTest userTest) {
    username=userTest.getName();
    password = userTest.getPassword();
    authorities = List.of(new SimpleGrantedAuthority(userTest.getRole()));
            //AuthorityUtils.commaSeparatedStringToAuthorityList(userTest.getRole());
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public @Nullable String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
