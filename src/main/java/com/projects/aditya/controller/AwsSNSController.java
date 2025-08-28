package com.projects.aditya.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.projects.aditya.Service.SNSDemoService;
import com.projects.aditya.dto.MessageEvent;

@RestController
@RequestMapping("/sns")
public class AwsSNSController {
	@Autowired
	private SNSDemoService snsDemoService;
	
	@GetMapping("/subscribe")
	public String enableSubscription(@RequestParam String protocol,@RequestParam String endpoint) {
		return snsDemoService.autoSubscription(protocol, endpoint);
	}

	@PostMapping
	public String publicMessageToTopic(@RequestBody MessageEvent message) {
		return snsDemoService.publishMessage(message.getEvent());
	}
}
