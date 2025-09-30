package com.Email.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Email.Entity.Email;

public interface EmailRepo extends JpaRepository<Email, Integer>{
	
}
