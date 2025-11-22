package com.tss.hibernateDemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tss.hibernateDemo.dto.EmailRequest;
import com.tss.hibernateDemo.service.EmailService;

@RestController
@RequestMapping("/api/email")
public class MailController {

	 @Autowired
	    private EmailService emailService;

	    @PostMapping("/sendEmail")
	    public String sendEmail(@RequestBody EmailRequest request) {
	        emailService.sendSimpleEmail(
	                request.getTo(),
	                request.getSubject(),
	                request.getBody()
	        );
	        return "Email sent successfully to " + request.getTo();
	    }
}
