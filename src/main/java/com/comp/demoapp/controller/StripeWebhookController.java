package com.comp.demoapp.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/stripe/webhook")
public class StripeWebhookController {
	
	// add slf4j logger object
//	private static final Logger logger = 
//			LoggerFactory.getLogger(StripeWebhookController.class);

    @PostMapping
    public String fulfill(@RequestBody String request) {
//    	logger.info("Received webhook request: {}", request);
    	log.info("Received webhook request: {}", request);
    	
    	return ""+request;
    }
}
