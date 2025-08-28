package com.projects.aditya.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.sns.SnsClient;

@Configuration
public class AwsSNS {
	private static Environment env;

	public AwsSNS(Environment env) {
		this.env = env;
	}
	
	
	@Bean
	public SnsClient snsClient() {
		  AwsBasicCredentials creds = AwsBasicCredentials.create(
	                env.getProperty("aws.accessKeyId"),
	                env.getProperty("aws.secretAccessKey")
	        );
		return SnsClient.builder()
				.region(Region.AF_SOUTH_1)
				 .region(Region.of(env.getProperty("aws.region", "ap-south-1"))) // default Mumbai
	                .credentialsProvider(StaticCredentialsProvider.create(creds))
	                .build();
	}
}
