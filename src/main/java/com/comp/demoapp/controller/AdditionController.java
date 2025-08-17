package com.comp.demoapp.controller;

import java.util.Random;

//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.comp.demoapp.pojo.AdditionRequest;
import com.comp.demoapp.pojo.AdditionResponse;
import com.comp.demoapp.service.AdditionService;
import com.comp.demoapp.service.MyService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/add")
@RequiredArgsConstructor
public class AdditionController {
	
	// add slf4j logger object
//	private static final Logger logger = 
//			LoggerFactory.getLogger(AdditionController.class);

	@Autowired
    private final AdditionService additionService;
	
	private final MyService myService;
	
	private final ApplicationContext applicationContext;
	private final Random random ;
	
//	public AdditionController(
//		MyService myService, ApplicationContext applicationContext) {   
//		
////		logger.info("*** AdditionController initialized.");   
//		log.info("*** AdditionController initialized.");
//		this.myService = myService;
//		
//		this.applicationContext = applicationContext;
//	}

    @PostMapping
    public AdditionResponse add(@RequestBody AdditionRequest request) {
    	log.info("Received addition request: {}", request);
    	
    	log.info(random.toString());
    	
    	// using applicationContext print all the spring beans
    	String[] beanNames = applicationContext.getBeanDefinitionNames();
    	log.info("Available Spring Beans:");
		for (String beanName : beanNames) {
			log.info("Bean Name: {}", beanName);
		}
    	
    	// dependency lookup
//    	myService = applicationContext.getBean(MyService.class);
//    	log.info("Using Depedency Lookup Value MyService: {}", myService);
    	
    	String message = myService.myMethod();
		log.info("Message from MyService: {}", message);
		
		int randomNumber = random.nextInt(100);
		
//		return new AdditionResponse(randomNumber);
    	return additionService.add(request);
    	
    }
}
