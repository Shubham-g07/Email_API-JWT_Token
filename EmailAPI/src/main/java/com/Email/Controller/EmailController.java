package com.Email.Controller;


import com.Email.Entity.Email;
import com.Email.Model.EmailModel;
import com.Email.Model.EmailResponse;
import com.Email.Repository.EmailRepo;
import com.Email.Service.EmailService;

import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
public class EmailController {

	@Autowired
	private EmailRepo emailRepo;
	
    @Autowired
    private EmailService emailService;


    @GetMapping("/welcome")
    public String welcome(){
        return "This is my Email API";
    }


    // API to send email
    @PostMapping("/sendEmail")
    public ResponseEntity<?> sendEmail(@RequestBody EmailModel request, @RequestHeader("Authorization") String header ){

    	
    	
        boolean result = emailService.sendEmail(request.getSubject(), request.getMsg(), request.getTo(), header);

        System.out.println(request);
        System.out.println(result);

        if (!result){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new EmailResponse("Failed to send email"));
        }

        return  ResponseEntity.ok(new EmailResponse("Email Sent Successfully"));
    }
    
    
    @PostMapping("/email/setUserId")
    public void setUID(@RequestBody Map<String, Integer> map) {
    	
    		Integer emailId = map.get("emailId");
    		Integer userId = map.get("userId");
    		
    		Optional<Email> oEmail = emailRepo.findById(emailId);
    		if(oEmail.isPresent()) {
    			Email email = oEmail.get();
    			email.setUserId(userId);
    			emailRepo.save(email);
    		}

    }
    
    
    
    
    
    
    
    
    
    
    

}
