package com.microservice.employee_app.openfeignclient;

import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.loadbalancer.core.RandomLoadBalancer;
import org.springframework.cloud.loadbalancer.core.ReactorLoadBalancer;
import org.springframework.cloud.loadbalancer.core.ServiceInstanceListSupplier;
import org.springframework.cloud.loadbalancer.support.LoadBalancerClientFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;

public class CustomLoadBalancedConfig {

//	@Bean
//	ReactorLoadBalancer<ServiceInstance> randomLoadBalancer(Environment environment,
//			LoadBalancerClientFactory loadBalancerClientFactory) {
//		String name = environment.getProperty(LoadBalancerClientFactory.PROPERTY_NAME);
//		return new RandomLoadBalancer(loadBalancerClientFactory
//				.getLazyProvider(name, ServiceInstanceListSupplier.class),
//				name);
//	}
	@Bean
	ReactorLoadBalancer<ServiceInstance> randomLoadBalancer(Environment env,LoadBalancerClientFactory lbClientFact){
		
		String name= env.getProperty(LoadBalancerClientFactory.PROPERTY_NAME);
		
		return new RandomLoadBalancer(
				lbClientFact.getLazyProvider(name, ServiceInstanceListSupplier.class)
				, name);
		
	}
}
