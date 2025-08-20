package com.example.CourseRegistrationSystem.service;

import com.example.CourseRegistrationSystem.model.UserPrincipal;
import com.example.CourseRegistrationSystem.model.Users;
import com.example.CourseRegistrationSystem.repository.UserDetailsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

//2.

@Service
public class MyUserDetailsService implements UserDetailsService {
    @Autowired
    UserDetailsRepo repo;

    @Override
    public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {
     Users user= repo.getByUserName(userName);
     if(user == null){
         throw new UsernameNotFoundException("user not found");
     }
     return new UserPrincipal(user);
    }
}
