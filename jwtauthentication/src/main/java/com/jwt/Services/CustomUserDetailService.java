package com.jwt.Services;

import com.jwt.Entity.User;
import com.jwt.Repository.UserRepo;
import com.jwt.model.CustomUserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Component
public class CustomUserDetailService implements UserDetailsService {


    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {
//        if (userName.equals("Durgesh")) {
//            User user = new User("Durgesh", "Durgesh123", new ArrayList<>());
//            System.out.println("Loaded user: " + user.getUsername() + " | password=" + user.getPassword());
//            return user;
//        } else {
//            throw new UsernameNotFoundException("User Not Found!!!");
//        }

        User user = this.userRepo.findByUserName(userName);

        if(user == null){
            throw new UsernameNotFoundException("User Not found");
        }else{
            return new CustomUserDetails(user);
        }

    }
}
