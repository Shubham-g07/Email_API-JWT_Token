package com.Email.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.Email.Entity.Email;
import com.Email.Repository.EmailRepo;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import java.time.ZonedDateTime;
import java.util.Properties;

@Service
public class EmailService {
	
	@Autowired
	private EmailRepo emailRepo;
	
	@Autowired
	private RestTemplate restTemplate;
	
	@Value("${auth.server.url}")
	private String authServerUrl;
	
	

    public boolean sendEmail(String subj, String msg, String to, String authHeader){

    	Email email = new Email();
    	email.setSentTo(to);
    	email.setMsg(msg);
    	email.setSubject(subj);
    	email.setSentAt(ZonedDateTime.now());
    	
    	Email savedEmail = emailRepo.save(email);
    	
    	String url = authServerUrl + "/Users/" + savedEmail.getEId() + "/addEmail";
    	
    	HttpHeaders headers = new HttpHeaders();
    	headers.setContentType(MediaType.APPLICATION_JSON);
    	headers.set("Authorization", authHeader);
    	
    	HttpEntity<Integer> requestEntity = new HttpEntity<>( savedEmail.getEId() ,headers);
    	
    	try {
    		
    		restTemplate.postForEntity(url, requestEntity , Void.class);
    		
    	}catch( Exception e ) {
    		e.printStackTrace();
    	}
    	
    	
        boolean f = false;

        String from = "shubhamgadhave987@gmail.com";

        final String password = "wkywdnsnnkprkptw";

        String host = "smtp.gmail.com";

        Properties properties = System.getProperties();


        properties.put("mail.smtp.host", host);
        properties.put("mail.smtp.port", "465");
        properties.put("mail.smtp.ssl.enable", "true");
        properties.put("mail.smtp.auth", "true");

        try {
        Session session = Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(from, password);
            }
        });

        session.setDebug(false);

        MimeMessage m = new MimeMessage(session);


            m.setFrom(from);

            m.addRecipient(Message.RecipientType.TO,new InternetAddress(to));

            m.setSubject(subj);

            m.setText(msg);

            Transport.send(m);

            System.out.println("Email sent!!!!!");

            f = true;

        }catch (Exception e){
            e.printStackTrace();
        }

        return f;
    }

}
