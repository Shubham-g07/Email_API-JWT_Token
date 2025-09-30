package com.Email.Entity;

import java.time.ZonedDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Email {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)	
	private int eId;
	
	private String sentTo;
	
	private String subject;
	
	private String msg;
	
	private ZonedDateTime sentAt;
	
	private int userId;
	
}
