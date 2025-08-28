package com.projects.aditya.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import software.amazon.awssdk.services.sns.SnsClient;
import software.amazon.awssdk.services.sns.model.PublishRequest;
import software.amazon.awssdk.services.sns.model.PublishResponse;
import software.amazon.awssdk.services.sns.model.SubscribeRequest;
import software.amazon.awssdk.services.sns.model.SubscribeResponse;

@Service
public class SNSDemoService {
	private static Environment env;

	public SNSDemoService(Environment env) {
		this.env = env;
	}

	
	@Autowired
	private SnsClient snsClient;
	
	
	public String autoSubscription(String protocol,String endpoint) {
		
		SubscribeRequest subscribeRequest=SubscribeRequest.builder()
				.topicArn( env.getProperty("aws.topicArn"))
				.protocol(protocol)
				.endpoint(endpoint)
				.build();
		SubscribeResponse subscribeResponse=snsClient.subscribe(subscribeRequest);
		return subscribeResponse.subscriptionArn();
		
	}
	
	
	
	
	public String publishMessage(String message) {
		PublishRequest publishRequest=PublishRequest.builder()
				.topicArn(env.getProperty("aws.topicArn"))
				.message(message)
				.build();
		 PublishResponse publishResponse= snsClient.publish(publishRequest);
		
		 return publishResponse.messageId();
		
	}
	
	
	
	
	
	
	
	
	
	
}
