package com.example.CourseRegistrationSystem.model;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

//3.


public class UserPrincipal implements UserDetails {

    private Users user;

    public UserPrincipal(Users user){
        this.user=user;
    }
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
//        return new SimpleGrantedAuthority("USER");
        return Collections.singleton(new SimpleGrantedAuthority("ROLE_"+user.getRole()));

    }

    @Override
    public String getPassword() {
        return user.getPassword();//this query is go to database
    }

    @Override
    public String getUsername() {
        return user.getUserName();
    }
}
