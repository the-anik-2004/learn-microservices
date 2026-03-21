package com.microservice.employee_app.openfeignclient;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.cloud.loadbalancer.annotation.LoadBalancerClient;
import org.springframework.context.annotation.Bean;

import feign.Feign;

@LoadBalancerClient(name="ADDRESS-APP",configuration=CustomLoadBalancedConfig.class)
public class AddressServiceLoadBalancer {

	@Bean
	@LoadBalanced
	public Feign.Builder feignBuilder(){
		return Feign.builder();
	}
}
