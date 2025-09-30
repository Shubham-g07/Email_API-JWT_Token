package com.jwt.Controller;


import com.jwt.Entity.User;
import com.jwt.Repository.UserRepo;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/Users")
public class UserController {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private UserRepo userRepo;

    @PostMapping("/{emailId}/addEmail")
    public ResponseEntity<?> addEmailToUser(@PathVariable int emailId, @AuthenticationPrincipal UserDetails userDetails){

        User user = userRepo.findByUserName(userDetails.getUsername());
        postUserID(userDetails, emailId);

        if(user == null) return ResponseEntity.notFound().build();

        user.getSentEmailIds().add(emailId);

        userRepo.save(user);

        return ResponseEntity.ok("Email id Added to user");
    }


    public void postUserID(UserDetails userDetails, Integer emailId){
        String username = userDetails.getUsername();
        int userId = userRepo.findByUserName(username).getUserId();

        System.out.println(userId);

        String emailServerURL = "http://localhost:8080/email/setUserId";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Integer> map = new HashMap<>();

        map.put("emailId", emailId);
        map.put("userId", userId);

        HttpEntity<Map<String, Integer>> requestEntity = new HttpEntity<>(map,headers);

        try{
            restTemplate.postForEntity(emailServerURL, requestEntity, Void.class);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}
